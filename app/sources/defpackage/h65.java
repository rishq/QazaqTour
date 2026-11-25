package defpackage;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h65 {
    public final zjc a;
    public final eor b;
    public final zjc c;
    public final l75 d;
    public final z85 e;
    public final io6 f;
    public final eyv g;
    public final v2y h;
    public final z64 i;

    public h65(zjc zjcVar, eor eorVar, zjc zjcVar2, l75 l75Var, z85 z85Var, io6 io6Var, eyv eyvVar) {
        eorVar.getClass();
        z85Var.getClass();
        io6Var.getClass();
        eyvVar.getClass();
        this.a = zjcVar;
        this.b = eorVar;
        this.c = zjcVar2;
        this.d = l75Var;
        this.e = z85Var;
        this.f = io6Var;
        this.g = eyvVar;
        this.h = myh.b(new in3(this, (byte) 10));
        this.i = new z64(this, (byte) 5);
    }

    public final g65 a(k4o k4oVar, d7o d7oVar, String str) {
        Object obj = this.b.get();
        obj.getClass();
        zjc zjcVar = this.a;
        Context contextRequireContext = zjcVar.b.requireContext();
        contextRequireContext.getClass();
        Resources resources = contextRequireContext.getResources();
        resources.getClass();
        mq50 mq50Var = new mq50((Object) new flc((mnc) obj, resources, this.e, this.f, this.g), (Object) d7oVar, (Object) k4oVar, (byte) 28);
        zjc zjcVar2 = this.c;
        l8i viewLifecycleOwner = zjcVar2.b.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
        l75 l75Var = this.d;
        n75 n75Var = new n75(w7iVarB, l75Var.a, l75Var.b, str);
        l8i viewLifecycleOwner2 = zjcVar2.b.getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        m7i lifecycle = viewLifecycleOwner2.getLifecycle();
        dnc dncVar = new dnc();
        Context contextRequireContext2 = zjcVar.b.requireContext();
        contextRequireContext2.getClass();
        kyo kyoVar = new kyo(lifecycle, bnc.d, mq50Var, dncVar, njc.b, new rp1(contextRequireContext2), n75Var);
        l8i viewLifecycleOwner3 = zjcVar2.b.getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        return new g65(kyoVar, new oyo(viewLifecycleOwner3, kyoVar, new cn40(10, new xi4((byte) 14)), this.i, Float.valueOf(0.0f)), n75Var);
    }
}
