package defpackage;

import com.alltrails.alltrails.R;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jd9 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jd9(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                oo3.l((List) obj4, (Collection) obj3, (rk5) obj, p45.i0(1));
                break;
            case 1:
                izh izhVar = (izh) obj4;
                hzh hzhVar = (hzh) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    jzh jzhVar = (jzh) izhVar.b.invoke();
                    int iD = hzhVar.c;
                    Object obj5 = hzhVar.a;
                    if ((iD >= jzhVar.a() || !jzhVar.e(iD).equals(obj5)) && (iD = jzhVar.d(obj5)) != -1) {
                        hzhVar.c = iD;
                    }
                    int i = iD;
                    if (i != -1) {
                        wceVar.F0(-1664741271);
                        eo1.g(jzhVar, izhVar.a, i, hzhVar.a, wceVar, 0);
                        wceVar.C();
                    } else {
                        wceVar.F0(-1664505826);
                        wceVar.C();
                    }
                    boolean zJ = wceVar.j(hzhVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new gzh(hzhVar, null == true ? 1 : 0);
                        wceVar.R0(objO0);
                    }
                    isg.f(obj5, (Function1) objO0, wceVar);
                } else {
                    wceVar.w0();
                }
                break;
            case 2:
                gh5 gh5Var = (gh5) obj4;
                Object obj6 = (q1i) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    gh5Var.invoke(obj6, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            case 3:
                Function0 function0 = (Function0) obj4;
                Function0 function1 = (Function0) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    ss4 ss4Var = ss4.i;
                    bpy bpyVar = new bpy(R.string.map_download_legacy_type_migration_title);
                    bpy bpyVar2 = new bpy(R.string.map_download_legacy_type_migration_description);
                    bpy bpyVar3 = new bpy(R.string.button_ok);
                    boolean zH = wceVar3.h(function0);
                    Object objO1 = wceVar3.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new k6k(function0, (byte) 2);
                        wceVar3.R0(objO1);
                    }
                    tb60 tb60Var = new tb60(bpyVar3, (Function0) objO1);
                    bpy bpyVar4 = new bpy(R.string.map_download_legacy_type_migration_description_cta);
                    boolean zH2 = wceVar3.h(function1);
                    Object objO2 = wceVar3.o0();
                    if (zH2 || objO2 == pk5Var) {
                        objO2 = new k6k(function1, (byte) 3);
                        wceVar3.R0(objO2);
                    }
                    ss4Var.a(bpyVar, tb60Var, new tb60(bpyVar4, (Function0) objO2), null, null, bpyVar2, null, null, null, null, wceVar3, 0, 0, 984);
                } else {
                    wceVar3.w0();
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                a930.h((eju) obj4, (gh5) obj3, (rk5) obj, p45.i0(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                a930.j(p45.i0(49), (gh5) obj3, (rk5) obj, (o7l) obj4);
                break;
            default:
                y3e y3eVar = (y3e) obj4;
                Object obj7 = (how) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    obj7.getClass();
                    y3eVar.invoke(obj7, wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ jd9(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
