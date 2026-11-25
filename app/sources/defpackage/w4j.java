package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.invalid.localmunity.localfeed.search.ui.LocalFeedSearchFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w4j implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ LocalFeedSearchFragment c;

    public /* synthetic */ w4j(LocalFeedSearchFragment localFeedSearchFragment, byte b) {
        this.b = b;
        this.c = localFeedSearchFragment;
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = 1;
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                fv5 fv5Var = LocalFeedSearchFragment.k;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(865506997, wceVar, new w4j(this.c, b)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                fv5 fv5Var2 = LocalFeedSearchFragment.k;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    LocalFeedSearchFragment localFeedSearchFragment = this.c;
                    uhl uhlVarD0 = ut3.d0(localFeedSearchFragment.b0().k, wceVar2, 0);
                    Object objO0 = wceVar2.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = new vmd();
                        wceVar2.R0(objO0);
                    }
                    vmd vmdVar = (vmd) objO0;
                    Object[] objArr = new Object[0];
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new nei((byte) 25);
                        wceVar2.R0(objO1);
                    }
                    uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO1, wceVar2, 48);
                    Unit unit = Unit.a;
                    boolean zJ = wceVar2.j(localFeedSearchFragment) | wceVar2.h(uhlVar);
                    Object objO2 = wceVar2.o0();
                    if (zJ || objO2 == pk5Var) {
                        snc sncVar = new snc(localFeedSearchFragment, vmdVar, uhlVar, null, (byte) 19);
                        wceVar2.R0(sncVar);
                        objO2 = sncVar;
                    }
                    isg.k(wceVar2, unit, (Function2) objO2);
                    e0t.r.z((p2v) uhlVarD0.getValue(), localFeedSearchFragment.b0().i, vmdVar, wceVar2, 384, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
