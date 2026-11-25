package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y020 extends u84 {
    @Override // defpackage.u84
    public final String v() {
        return "INSERT OR ABORT INTO `UserListItem2` (`id`,`remoteId`,`listLocalId`,`type`,`itemRemoteId`,`itemLocalId`,`sortOrder`,`markedForSync`,`markedForDeletion`,`createdAt`,`updatedAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
    }
}
