package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uye {
    public final mqe a;

    public uye(mqe mqeVar) {
        this.a = mqeVar;
    }

    public final String a(nnx nnxVar) {
        nnxVar.getClass();
        boolean zBooleanValue = ((Boolean) ((ozq) this.a.c).a(dqr.FreeTrial1mPeakEnabled, Boolean.FALSE, kzq.Apply)).booleanValue();
        if (nnxVar.equals(lnx.INSTANCE)) {
            return zBooleanValue ? "freetrial1m" : "freetrial";
        }
        if (nnxVar.equals(mnx.INSTANCE)) {
            return "freetrial";
        }
        k530.a();
        return null;
    }
}
