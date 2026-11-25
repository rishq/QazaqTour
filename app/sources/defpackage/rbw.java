package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class rbw {
    public static final rie toGeoBounds(qbw qbwVar) {
        qbwVar.getClass();
        return new rie(new vie(qbwVar.getNortheast().getLatitude(), qbwVar.getSouthwest().getLongitude(), (n3l) null), new vie(qbwVar.getNortheast().getLatitude(), qbwVar.getNortheast().getLongitude(), (n3l) null), new vie(qbwVar.getSouthwest().getLatitude(), qbwVar.getSouthwest().getLongitude(), (n3l) null), new vie(qbwVar.getSouthwest().getLatitude(), qbwVar.getNortheast().getLongitude(), (n3l) null));
    }

    public static final qbw toSimpleBounds(rie rieVar) {
        rieVar.getClass();
        vie vieVar = rieVar.c;
        lcw lcwVar = new lcw(vieVar.b, vieVar.c);
        vie vieVar2 = rieVar.b;
        return new qbw(lcwVar, new lcw(vieVar2.b, vieVar2.c));
    }
}
