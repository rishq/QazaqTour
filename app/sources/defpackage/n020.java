package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class n020 {
    public static final m020 a(fy10 fy10Var) {
        s320 s320VarA;
        fy10Var.getClass();
        long localId = fy10Var.getLocalId();
        long remoteId = fy10Var.getRemoteId();
        i2l metadata = fy10Var.getMetadata();
        String createdAt = metadata != null ? metadata.getCreatedAt() : null;
        i2l metadata2 = fy10Var.getMetadata();
        String updatedAt = metadata2 != null ? metadata2.getUpdatedAt() : null;
        long userId = fy10Var.getUserId();
        String name = fy10Var.getName();
        String description = fy10Var.getDescription();
        fy10.b type = fy10Var.getType();
        if (type == null || (s320VarA = l020.a(type)) == null) {
            s320VarA = s320.Custom;
        }
        boolean needsReorder = fy10Var.getNeedsReorder();
        Integer order = fy10Var.getOrder();
        a privacyLevel = fy10Var.getPrivacyLevel();
        if (privacyLevel == null) {
            privacyLevel = a.d.INSTANCE;
        }
        return new m020(localId, remoteId, createdAt, updatedAt, userId, name, description, s320VarA, needsReorder, order, privacyLevel, fy10Var.getIsCollaborative(), fy10Var.getMarkedForSync(), fy10Var.getMarkedForDeletion(), fy10Var.getOwnerId());
    }
}
