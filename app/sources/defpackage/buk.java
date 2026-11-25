package defpackage;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class buk implements Function0 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final int g;
    public final Object h;

    public buk(q9f q9fVar, i9f i9fVar, int i, Function1 function1, Function1 function2, uhl uhlVar) {
        this.b = (byte) 2;
        this.c = q9fVar;
        this.d = i9fVar;
        this.g = i;
        this.e = function1;
        this.f = function2;
        this.h = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.h;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                return CollectionsKt.M0(((b79) ((cuk) obj3).a.a).e.u((b1) obj2, (s4) obj, (cf1) obj5, this.g, (xmr) obj4));
            case 1:
                return CollectionsKt.M0(((b79) ((cuk) obj3).a.a).e.v((b1) obj2, (s4) obj, (cf1) obj5, this.g, (xmr) obj4));
            default:
                Function1 function1 = (Function1) obj5;
                q9f q9fVar = (q9f) obj3;
                if (Intrinsics.f((q9f) ((uhl) obj4).getValue(), q9fVar)) {
                    function1.invoke(null);
                } else {
                    ((Function1) obj).invoke(new zaf(0L, new laf(((i9f) obj2).b, this.g)));
                    function1.invoke(q9fVar);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ buk(cuk cukVar, b1 b1Var, s4 s4Var, cf1 cf1Var, int i, xmr xmrVar, byte b) {
        this.b = b;
        this.c = cukVar;
        this.d = b1Var;
        this.e = s4Var;
        this.f = cf1Var;
        this.g = i;
        this.h = xmrVar;
    }
}
