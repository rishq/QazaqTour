package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jt10 extends ht10 {
    @Override // defpackage.ht10, defpackage.r3l
    public final void a(q0e q0eVar) {
        q0eVar.getClass();
        super.a(q0eVar);
        tfj.b(this.c.a(), "UserDatabase", "UserFavoriteActivityMigration", null, 12);
        String user_favorite_activity_table_name = tx10.Companion.getUSER_FAVORITE_ACTIVITY_TABLE_NAME();
        q0eVar.g("CREATE TABLE IF NOT EXISTS `" + user_favorite_activity_table_name + "` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userLocalId` INTEGER NOT NULL, `trailAttributeId` INTEGER NOT NULL)");
        q0eVar.g("CREATE  INDEX IF NOT EXISTS `index_UserFavoriteActivity_userLocalId_trailAttributeId` ON `" + user_favorite_activity_table_name + "` (`userLocalId`, `trailAttributeId`)");
    }
}
