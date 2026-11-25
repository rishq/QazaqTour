package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.text.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nip extends bl20 {
    public final ov9 c;
    public final ozq d;
    public final e6x e;
    public final g1s f;
    public final sm3 g;
    public final eh4 h;

    public nip(ov9 ov9Var, ozq ozqVar) {
        Object value;
        ozq ozqVar2;
        iip iipVar;
        kzq kzqVar;
        ozqVar.getClass();
        this.c = ov9Var;
        this.d = ozqVar;
        Continuation continuation = null;
        e6x e6xVarO = al6.O(new kip(null, null, isg.H(new ukl[0]), isg.H(new k0x[0])));
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
        sm3 sm3VarI = ut3.I(Integer.MAX_VALUE, null, null, 6);
        this.g = sm3VarI;
        this.h = j740.t(sm3VarI);
        do {
            value = e6xVarO.getValue();
            ozqVar2 = this.d;
            iipVar = iip.ParkPassportLatitude;
            kzqVar = kzq.Apply;
        } while (!e6xVarO.k(value, kip.a((kip) value, b.f((String) ozqVar2.a(iipVar, "", kzqVar)), b.f((String) this.d.a(iip.ParkPassportLongitude, "", kzqVar)), null, null, 12)));
        ln1.f0(a930.G(this), null, null, new lip(this, continuation, (byte) 1), 3);
        ln1.f0(a930.G(this), null, null, new lip(this, continuation, (byte) 2), 3);
    }
}
