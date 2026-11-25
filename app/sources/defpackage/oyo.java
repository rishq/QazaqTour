package defpackage;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oyo extends d8v {
    public static final v2y r = myh.b(new vpo(9));
    public final a5 g;
    public final u7w h;
    public final Function1 i;
    public final Float j;
    public final d8v k;
    public final d8v l;
    public final d8v m;
    public final d8v n;
    public final v2y o;
    public final v2y p;
    public final v2y q;

    public oyo(l8i l8iVar, a5 a5Var, u7w u7wVar, Function1 function1, Float f) {
        l8iVar.getClass();
        u7wVar.getClass();
        function1.getClass();
        this.g = a5Var;
        this.h = u7wVar;
        this.i = function1;
        this.j = f;
        d8v d8vVar = new d8v();
        this.k = d8vVar;
        d8v d8vVar2 = new d8v();
        this.l = d8vVar2;
        d8v d8vVar3 = new d8v();
        this.m = d8vVar3;
        d8v d8vVar4 = new d8v();
        d8vVar4.k(d8vVar2);
        d8vVar4.k(d8vVar);
        d8vVar4.k(d8vVar3);
        this.n = d8vVar4;
        final byte b = 1;
        l3j.E(l3j.J(a5Var.y(), new ixn((byte) 23))).e(l8iVar, new vs6(new i46(this, b), (byte) 4));
        final byte b2 = 2;
        l3j.E(l3j.J(a5Var.y(), new ixn((byte) 24))).e(l8iVar, new vs6(new i46(this, b2), (byte) 4));
        l3j.E(l3j.J(a5Var.y(), new ixn((byte) 25))).e(l8iVar, new vs6(new i46(this, (byte) 3), (byte) 4));
        l3j.E(l3j.J(a5Var.y(), new ixn((byte) 26))).e(l8iVar, new vs6(new i46(this, (byte) 4), (byte) 4));
        this.o = myh.b(new Function0(this) { // from class: nyo
            public final /* synthetic */ oyo c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                oyo oyoVar = this.c;
                switch (b3) {
                    case 0:
                        return oyoVar.h.p();
                    case 1:
                        return oyoVar.h.b();
                    default:
                        ArrayList arrayListO = oyoVar.h.o();
                        Float f2 = oyoVar.j;
                        if (f2 == null) {
                            return arrayListO;
                        }
                        float fFloatValue = f2.floatValue();
                        ((Number) oyo.r.getValue()).longValue();
                        return CollectionsKt.s0(a.c(new cg20(fFloatValue)), arrayListO);
                }
            }
        });
        final byte b3 = 0;
        this.p = myh.b(new Function0(this) { // from class: nyo
            public final /* synthetic */ oyo c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                oyo oyoVar = this.c;
                switch (b4) {
                    case 0:
                        return oyoVar.h.p();
                    case 1:
                        return oyoVar.h.b();
                    default:
                        ArrayList arrayListO = oyoVar.h.o();
                        Float f2 = oyoVar.j;
                        if (f2 == null) {
                            return arrayListO;
                        }
                        float fFloatValue = f2.floatValue();
                        ((Number) oyo.r.getValue()).longValue();
                        return CollectionsKt.s0(a.c(new cg20(fFloatValue)), arrayListO);
                }
            }
        });
        this.q = myh.b(new Function0(this) { // from class: nyo
            public final /* synthetic */ oyo c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b;
                oyo oyoVar = this.c;
                switch (b4) {
                    case 0:
                        return oyoVar.h.p();
                    case 1:
                        return oyoVar.h.b();
                    default:
                        ArrayList arrayListO = oyoVar.h.o();
                        Float f2 = oyoVar.j;
                        if (f2 == null) {
                            return arrayListO;
                        }
                        float fFloatValue = f2.floatValue();
                        ((Number) oyo.r.getValue()).longValue();
                        return CollectionsKt.s0(a.c(new cg20(fFloatValue)), arrayListO);
                }
            }
        });
    }

    public final void y(p0p p0pVar) {
        p0pVar.getClass();
        this.g.A(p0pVar);
    }
}
