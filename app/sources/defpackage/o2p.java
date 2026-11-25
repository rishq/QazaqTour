package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class o2p {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        soy[] soyVarArr = qoy.b;
        a = qoy.c;
    }

    public static final n2p a(n2p n2pVar, int i, int i2, long j, yly ylyVar, kfq kfqVar, tbi tbiVar, int i3, int i4, nny nnyVar) {
        long j2;
        int i5 = i;
        int i6 = i2;
        long j3 = j;
        yly ylyVar2 = ylyVar;
        kfq kfqVar2 = kfqVar;
        tbi tbiVar2 = tbiVar;
        int i7 = i3;
        int i8 = i4;
        nny nnyVar2 = nnyVar;
        if (i5 == 0 || i5 == n2pVar.a) {
            soy[] soyVarArr = qoy.b;
            if ((j3 & 1095216660480L) == 0) {
                j2 = 0;
            } else {
                j2 = 0;
                if (qoy.a(j3, n2pVar.c)) {
                }
            }
            if ((ylyVar2 == null || ylyVar2.equals(n2pVar.d)) && ((i6 == 0 || i6 == n2pVar.b) && ((kfqVar2 == null || kfqVar2.equals(n2pVar.e)) && ((tbiVar2 == null || tbiVar2.equals(n2pVar.f)) && ((i7 == 0 || i7 == n2pVar.g) && ((i8 == 0 || i8 == n2pVar.h) && (nnyVar2 == null || nnyVar2.equals(n2pVar.i)))))))) {
                return n2pVar;
            }
        } else {
            j2 = 0;
        }
        soy[] soyVarArr2 = qoy.b;
        if ((j3 & 1095216660480L) == j2) {
            j3 = n2pVar.c;
        }
        if (ylyVar2 == null) {
            ylyVar2 = n2pVar.d;
        }
        if (i5 == 0) {
            i5 = n2pVar.a;
        }
        if (i6 == 0) {
            i6 = n2pVar.b;
        }
        kfq kfqVar3 = n2pVar.e;
        if (kfqVar3 != null && kfqVar2 == null) {
            kfqVar2 = kfqVar3;
        }
        if (tbiVar2 == null) {
            tbiVar2 = n2pVar.f;
        }
        if (i7 == 0) {
            i7 = n2pVar.g;
        }
        if (i8 == 0) {
            i8 = n2pVar.h;
        }
        if (nnyVar2 == null) {
            nnyVar2 = n2pVar.i;
        }
        return new n2p(i5, i6, j3, ylyVar2, kfqVar2, tbiVar2, i7, i8, nnyVar2);
    }
}
