package com.fecamp19.backend.models.iam;

public interface CamperWithRemarkCount {
    Camper getCamper();
    Long getTotalRemarks();
    Long getUnreadRemarks();
}
