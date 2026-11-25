package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sxu implements oj8 {
    public final Map a;

    public sxu() {
        si8 si8Var = new si8();
        si8Var.a("action_type", "Set to edit a trail activity", new mi8("edit"));
        si8Var.a("showMemory", "Whether to show the recap.", wq60.q(si8Var));
        Unit unit = Unit.a;
        this.a = sjk.m(si8Var.a);
    }

    @Override // defpackage.oj8
    public final Object a(ji8 ji8Var, Continuation continuation) {
        srl srlVar = new srl(null, ezf.Default, kib.INSTANCE, true);
        scs scsVar = new scs(pjf.T(ji8Var, "activitySlug"));
        String strB = ji8Var.b("action_type");
        if (strB == null) {
            strB = "";
        }
        boolean zEquals = strB.equals("edit");
        String strB2 = ji8Var.b("showMemory");
        Boolean boolO0 = strB2 != null ? StringsKt.o0(strB2) : null;
        return new rol(w52.X(new oul[]{srlVar, new etl(scsVar, zEquals, true, boolO0 != null ? boolO0.booleanValue() : false, null, null)}));
    }

    @Override // defpackage.oj8
    public final List c() {
        ArrayList arrayList = new ArrayList();
        List listX = w52.X(new mj8[]{new cj8("screen"), new cj8("recording"), new ej8("activitySlug")});
        h18.v(arrayList, listX, listX);
        Unit unit = Unit.a;
        return CollectionsKt.M0(arrayList);
    }

    @Override // defpackage.oj8
    public final String getName() {
        return "ScreenRecordingStrategy";
    }

    @Override // defpackage.oj8
    public final Map getParameters() {
        return this.a;
    }
}
