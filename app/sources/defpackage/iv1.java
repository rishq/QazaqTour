package defpackage;

import android.os.Bundle;
import com.alltrails.shared.poi.ui.page.PoiPageType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iv1 extends lwx implements Function2 {
    public final /* synthetic */ boq h;
    public final /* synthetic */ nml i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv1(boq boqVar, nml nmlVar, Continuation continuation) {
        super(2, continuation);
        this.h = boqVar;
        this.i = nmlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new iv1(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((iv1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        Bundle bundleB = this.i.i.b();
        if (bundleB == null) {
            k530.f("PoiIdArg is, required");
            return null;
        }
        this.h.C6(bundleB.getLong("key_poi_id"), PoiPageType.ArFinder.b);
        return Unit.a;
    }
}
