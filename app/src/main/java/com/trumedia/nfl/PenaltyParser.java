package com.trumedia.nfl;

import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PenaltyParser {

    public enum PenaltyResult { ACCEPTED, DECLINED, OFFSETTING, SUPERSEDED }

    public static List<PenaltyDetail> parsePenalties(String playDesc) throws PenaltyParsingException {
        List<PenaltyDetail> penalties = new LinkedList<>();

        Pattern penaltyPattern = Pattern.compile(
                "(?i)penalty on\\s+" +
                        "([A-Z]{2,3})" +
                        "(?:-([0-9]+-[A-Za-z.'-]+(?:\\s+[A-Za-z.'-]+)*))?" +
                        ",\\s+" +
                        "([^,]+?)" +
                        "(?:,\\s*(\\d+) yard[s]?)?" +
                        "(?:,\\s*(declined|offsetting|superseded))?" +
                        "(?:,\\s*(enforced at\\s*([A-Z]{2,3}?\\s*\\d+|\\d+)|" +
                        "enforced in End Zone|" +
                        "enforced between downs|" +
                        "placed at\\s*([A-Z]{2,3}?\\s*\\d+|\\d+)|" +
                        "Kickoff Out of Bounds|" +
                        "Kickoff Short of Landing Zone))?" +
                        "(?:,\\s*(SAFETY))?" +
                        "(?:\\s*-\\s*No Play)?\\.", Pattern.MULTILINE
        );

        Matcher matcher = penaltyPattern.matcher(playDesc);

        while (matcher.find()) {
            String team = safeGroup(matcher, 1);
            String player = safeGroup(matcher, 2);
            String type = safeGroup(matcher, 3);
            String yardsRaw = safeGroup(matcher, 4);
            String resultRaw = safeGroup(matcher, 5);

            String enforcedAt = safeGroup(matcher, 6);
            String safety = safeGroup(matcher, 7);

            if (enforcedAt == null) {
                String descLower = playDesc.toLowerCase();
                if (descLower.contains("enforced between downs")) {
                    enforcedAt = "between downs";
                } else if (descLower.contains("kickoff out of bounds")) {
                    enforcedAt = "kickoff out of bounds";
                } else if (descLower.contains("kickoff short of landing zone")) {
                    enforcedAt = "kickoff short of landing zone";
                } else if (descLower.contains("enforced in end zone")) {
                    enforcedAt = "end zone";
                }
            }
            if (safety != null) {
                enforcedAt = enforcedAt != null ? enforcedAt + ", SAFETY" : "SAFETY";
            }

            PenaltyDetail detail = new PenaltyDetail();
            detail.setTeam(team);
            detail.setPlayer(player != null ? player.toLowerCase() : null);
            detail.setType(type != null ? type.trim().toLowerCase().replaceAll("\\s+", "") : null);
            detail.setYards(yardsRaw != null ? Integer.parseInt(yardsRaw) : null);
            detail.setEnforcedAt(enforcedAt);

            // Determine result
            if (resultRaw == null) {
                detail.setResult(PenaltyResult.ACCEPTED);
            } else if (resultRaw.equalsIgnoreCase("declined")) {
                detail.setResult(PenaltyResult.DECLINED);
            } else if (resultRaw.equalsIgnoreCase("offsetting")) {
                detail.setResult(PenaltyResult.OFFSETTING);
            } else {
                detail.setResult(PenaltyResult.SUPERSEDED);
            }

            penalties.add(detail);
        }

        if (penalties.isEmpty()){
            System.out.println(playDesc);
        }

        return penalties;
    }

    private static String safeGroup(Matcher matcher, int group) {
        return (group <= matcher.groupCount()) ? matcher.group(group) : null;
    }
}