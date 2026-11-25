package com.alltrails.alltrails.ui.homepage;

import com.alltrails.explore.header.ui.ExploreHeaderViewState;
import defpackage.b6x;
import defpackage.e6x;
import defpackage.ga6;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.vo6;
import defpackage.y3e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends lwx implements y3e {
    public /* synthetic */ boolean h;
    public /* synthetic */ Pair i;
    public final /* synthetic */ c j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Continuation continuation) {
        super(3, continuation);
        this.j = cVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a aVar = new a(this.j, (Continuation) obj3);
        aVar.h = zBooleanValue;
        aVar.i = (Pair) obj2;
        return aVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        ExploreHeaderViewState exploreHeaderViewStateU4;
        Object value2;
        Object value3;
        ExploreHeaderViewState exploreHeaderViewStateU5;
        c cVar = this.j;
        ga6 ga6Var = cVar.f;
        b6x b6xVar = cVar.d;
        boolean z = this.h;
        Pair pair = this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        HomepageState homepageState = (HomepageState) pair.b;
        HomepageState homepageState2 = (HomepageState) pair.c;
        if (homepageState2 instanceof HomepageState.InputMode) {
            b6xVar.getClass();
            e6x e6xVar = b6xVar.c;
            do {
                value3 = e6xVar.getValue();
                ((ExploreHeaderViewState) b6xVar.U4()).getClass();
                exploreHeaderViewStateU5 = cVar.U4();
                ga6Var.getClass();
                exploreHeaderViewStateU5.getClass();
            } while (!e6xVar.k(value3, ExploreHeaderViewState.c(exploreHeaderViewStateU5, null, false, 0, z, false, 0.0f, false, null, 247)));
        } else {
            if (!Intrinsics.f(homepageState2, HomepageState.Default.c) && !Intrinsics.f(homepageState2, HomepageState.HybridListResults.c) && !Intrinsics.f(homepageState2, HomepageState.HybridMapResults.c) && !Intrinsics.f(homepageState2, HomepageState.HybridSplitResults.c)) {
                k530.a();
                return null;
            }
            if (homepageState instanceof HomepageState.InputMode) {
                b6xVar.getClass();
                e6x e6xVar2 = b6xVar.c;
                do {
                    value = e6xVar2.getValue();
                    ((ExploreHeaderViewState) b6xVar.U4()).getClass();
                    exploreHeaderViewStateU4 = cVar.U4();
                    ga6Var.getClass();
                    exploreHeaderViewStateU4.getClass();
                } while (!e6xVar2.k(value, ExploreHeaderViewState.c(exploreHeaderViewStateU4, null, false, 0, true, false, 0.0f, false, null, 247)));
                e6x e6xVar3 = cVar.A;
                do {
                    value2 = e6xVar3.getValue();
                    ((Number) value2).intValue();
                } while (!e6xVar3.k(value2, 0));
            }
        }
        return Unit.a;
    }
}
