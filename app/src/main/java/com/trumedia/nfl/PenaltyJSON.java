package com.trumedia.nfl;

import org.json.JSONObject;

public class PenaltyJSON
{
    private final PenaltyDetail penaltyDetail;

    public PenaltyJSON(PenaltyDetail penaltyDetail)
    {
        this.penaltyDetail = penaltyDetail;
    }

    public JSONObject toJSONObject()
    {
        JSONObject obj = new JSONObject();

        obj.put("result", penaltyDetail.getResult().toString());
        obj.put("team", penaltyDetail.getTeam());
        obj.put("type", penaltyDetail.getType());
        obj.put("player", penaltyDetail.getPlayer());

        if (penaltyDetail.getYards() != null) {
            obj.put("yards", penaltyDetail.getYards());
        }

        if (penaltyDetail.getEnforcedAt() != null) {
            obj.put("enforcedAt", penaltyDetail.getEnforcedAt());
        }

        // Only include automaticFirstDown if true
        if (penaltyDetail.isAutomaticFirstDown()) {
            obj.put("automaticFirstDown", true);
        }

        return obj;
    }
}