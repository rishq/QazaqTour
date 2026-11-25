package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zmt implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hnt c;
    public final /* synthetic */ long d;

    public /* synthetic */ zmt(hnt hntVar, long j, byte b) {
        this.b = b;
        this.c = hntVar;
        this.d = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        long j = this.d;
        hnt hntVar = this.c;
        jnt jntVar = (jnt) obj;
        switch (b) {
            case 0:
                jntVar.getClass();
                vs5 vs5Var = hntVar.e;
                jnt jntVarU4 = hntVar.U4();
                vs5Var.getClass();
                jntVarU4.getClass();
                emt emtVar = (emt) jntVarU4.b.get(Long.valueOf(j));
                if (emtVar == null) {
                    return jntVarU4;
                }
                vkt vktVar = emtVar.n;
                return vs5.l(jntVarU4, j, emt.a(emtVar, null, vkt.a(vktVar, null, null, null, f9j.J(vktVar.f), false, 191), 516095));
            case 1:
                jntVar.getClass();
                vs5 vs5Var2 = hntVar.e;
                jnt jntVarU5 = hntVar.U4();
                vs5Var2.getClass();
                jntVarU5.getClass();
                emt emtVar2 = (emt) jntVarU5.b.get(Long.valueOf(j));
                return emtVar2 == null ? jntVarU5 : vs5.l(jntVarU5, j, emt.a(emtVar2, null, vkt.a(emtVar2.n, null, null, null, null, true, ModuleDescriptor.MODULE_VERSION), 516095));
            default:
                jntVar.getClass();
                vs5 vs5Var3 = hntVar.e;
                jnt jntVarU6 = hntVar.U4();
                vs5Var3.getClass();
                jntVarU6.getClass();
                emt emtVar3 = (emt) jntVarU6.b.get(Long.valueOf(j));
                return emtVar3 == null ? jntVarU6 : vs5.l(jntVarU6, j, emt.a(emtVar3, null, vkt.a(emtVar3.n, null, null, null, b610.DisplayOriginalText, false, 63), 516095));
        }
    }
}
