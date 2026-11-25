package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class it10 extends ht10 {
    @Override // defpackage.ht10, defpackage.r3l
    public final void a(q0e q0eVar) {
        q0eVar.getClass();
        super.a(q0eVar);
        ofy ofyVar = this.c;
        tfj.b(ofyVar.a(), "UserDatabase", "UserPrivacyMigration", null, 12);
        try {
            q0eVar.g("CREATE TABLE IF NOT EXISTS `" + lt10.Companion.getUSER_DEFAULT_PRIVACY_LEVEL_TABLE_NAME() + "` (`privacyPreferenceType` TEXT PRIMARY KEY NOT NULL, `privacyPreferenceLevel` TEXT NOT NULL)");
        } catch (Throwable th) {
            tfj.k(ofyVar.a(), "UserPrivacyMigration", "migration failure", th, null, null, 24);
        }
    }
}
