package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class lrb {
    public static bsb a(orb.c cVar) {
        if (cVar.getDifficulty() != null) {
            int i = krb.a[cVar.getDifficulty().ordinal()];
            if (i == 1) {
                return bsb.Easy;
            }
            if (i == 2) {
                return bsb.Moderate;
            }
            if (i == 3) {
                return bsb.Hard;
            }
            if (i == 4) {
                return bsb.Strenuous;
            }
            k530.a();
            return null;
        }
        if (cVar.getDifficultyRating() == null) {
            return bsb.Hard;
        }
        int i2 = krb.b[k600.Companion.parseFromRating(cVar.getDifficultyRating().intValue()).ordinal()];
        if (i2 == 1) {
            return bsb.Easy;
        }
        if (i2 == 2) {
            return bsb.Moderate;
        }
        if (i2 == 3) {
            return bsb.Hard;
        }
        if (i2 == 4) {
            return bsb.Strenuous;
        }
        k530.a();
        return null;
    }
}
