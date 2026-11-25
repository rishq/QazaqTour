package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jk7 implements y3e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ w5x c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ jk7(w5x w5xVar, Function1 function1) {
        this.c = w5xVar;
        this.d = function1;
    }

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
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        Function1 function1 = this.d;
        w5x w5xVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    nn1.p(((nk7) w5xVar.getValue()).e, function1, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                e3o e3oVar = e3o.u;
                ((od1) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
                    qwy qwyVar = (qwy) w5xVar.getValue();
                    if (qwyVar == null) {
                        wceVar2.F0(-1481393256);
                        wceVar2.w(false);
                    } else {
                        cpy cpyVar = qwyVar.a;
                        wceVar2.F0(-1481393255);
                        cwy cwyVar = qwyVar.b;
                        int i = cwyVar == null ? -1 : ywk.b[cwyVar.ordinal()];
                        pk5 pk5Var = qk5.a;
                        if (i == -1) {
                            wceVar2.F0(-463326010);
                            boolean zH = wceVar2.h(function1);
                            Object objO0 = wceVar2.o0();
                            if (zH || objO0 == pk5Var) {
                                objO0 = new ksk(function1, (byte) 7);
                                wceVar2.R0(objO0);
                            }
                            e3oVar.g(cpyVar, (Function0) objO0, null, c39.SHORT, null, null, null, null, null, null, null, false, wceVar2, 3072, 0, 4084);
                            wceVar2.w(false);
                        } else {
                            if (i != 1) {
                                throw yjx.p(wceVar2, -463349304, false);
                            }
                            wceVar2.F0(-463344496);
                            boolean zH2 = wceVar2.h(function1);
                            Object objO1 = wceVar2.o0();
                            byte b2 = 6;
                            if (zH2 || objO1 == pk5Var) {
                                objO1 = new ksk(function1, b2);
                                wceVar2.R0(objO1);
                            }
                            Function0 function0 = (Function0) objO1;
                            c39 c39Var = c39.LONG;
                            cpy bpyVar = new bpy(R.string.share_memory_open);
                            boolean zJ = wceVar2.j(context);
                            Object objO2 = wceVar2.o0();
                            if (zJ || objO2 == pk5Var) {
                                objO2 = new zs4(context, (byte) 6);
                                wceVar2.R0(objO2);
                            }
                            e3oVar.g(cpyVar, function0, null, c39Var, null, null, bpyVar, null, null, (Function0) objO2, null, false, wceVar2, 3072, 0, 3508);
                            wceVar2.w(false);
                        }
                        wceVar2.w(false);
                    }
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ jk7(Function1 function1, w5x w5xVar) {
        this.d = function1;
        this.c = w5xVar;
    }
}
