package com.braze.ui.actions.brazeactions.steps;

import defpackage.ixr;
import defpackage.p1d;
import defpackage.unh;
import defpackage.vlv;
import defpackage.wo00;
import defpackage.x9a;
import defpackage.y9a;
import defpackage.zlv;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class StepData$args$2 extends unh implements Function0<List<? extends Object>> {
    final /* synthetic */ StepData this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepData$args$2(StepData stepData) {
        super(0);
        this.this$0 = stepData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<Object> invoke() {
        Iterator wo00Var;
        JSONArray jSONArrayOptJSONArray = this.this$0.getSrcJson().optJSONArray("args");
        if (jSONArrayOptJSONArray == null) {
            y9a.b.getClass();
            wo00Var = x9a.b;
        } else {
            wo00Var = new wo00(zlv.o(new p1d(CollectionsKt.J(ixr.l(0, jSONArrayOptJSONArray.length())), true, new StepData$args$2$invoke$$inlined$iterator$1(jSONArrayOptJSONArray)), new StepData$args$2$invoke$$inlined$iterator$2(jSONArrayOptJSONArray)));
        }
        return zlv.r(vlv.b(wo00Var));
    }
}
