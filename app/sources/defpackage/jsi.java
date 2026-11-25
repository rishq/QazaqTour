package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.navigator.liveshare.ui.LiveShareExpiringLinkDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jsi implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ LiveShareExpiringLinkDialog c;

    public /* synthetic */ jsi(LiveShareExpiringLinkDialog liveShareExpiringLinkDialog, byte b) {
        this.b = b;
        this.c = liveShareExpiringLinkDialog;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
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
        l7l l7lVar = l7l.b;
        boolean z = false;
        final LiveShareExpiringLinkDialog liveShareExpiringLinkDialog = this.c;
        final byte b2 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    liveShareExpiringLinkDialog.g0(wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                liveShareExpiringLinkDialog.d0((rk5) obj, p45.i0(1));
                break;
            case 2:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    bpy bpyVar = new bpy(R.string.live_share_share_new_link);
                    o7l o7lVarC = u2j.C(phw.e(l7lVar, 1.0f), "live_share_expiring_share_button", wceVar2);
                    boolean zJ = wceVar2.j(liveShareExpiringLinkDialog);
                    Object objO0 = wceVar2.o0();
                    Object obj3 = objO0;
                    if (zJ || objO0 == pk5Var) {
                        final boolean z2 = z ? 1 : 0;
                        Function0 function0 = new Function0() { // from class: ksi
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b3 = z2;
                                LiveShareExpiringLinkDialog liveShareExpiringLinkDialog2 = liveShareExpiringLinkDialog;
                                switch (b3) {
                                    case 0:
                                        liveShareExpiringLinkDialog2.s.invoke();
                                        liveShareExpiringLinkDialog2.V(false, false);
                                        break;
                                    default:
                                        liveShareExpiringLinkDialog2.V(false, false);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(function0);
                        obj3 = function0;
                    }
                    jy9Var.E(bpyVar, null, (Function0) obj3, o7lVarC, null, false, false, null, null, 0, 0, wceVar2, 48, 4080);
                } else {
                    wceVar2.w0();
                }
                break;
            case 3:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    jy9 jy9Var2 = jy9.r;
                    bpy bpyVar2 = new bpy(R.string.live_share_close);
                    o7l o7lVarC2 = u2j.C(phw.e(l7lVar, 1.0f), "live_share_expiring_close_button", wceVar3);
                    boolean zJ2 = wceVar3.j(liveShareExpiringLinkDialog);
                    Object objO1 = wceVar3.o0();
                    Object obj4 = objO1;
                    if (zJ2 || objO1 == pk5Var) {
                        Function0 function1 = new Function0() { // from class: ksi
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b3 = b2;
                                LiveShareExpiringLinkDialog liveShareExpiringLinkDialog2 = liveShareExpiringLinkDialog;
                                switch (b3) {
                                    case 0:
                                        liveShareExpiringLinkDialog2.s.invoke();
                                        liveShareExpiringLinkDialog2.V(false, false);
                                        break;
                                    default:
                                        liveShareExpiringLinkDialog2.V(false, false);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar3.R0(function1);
                        obj4 = function1;
                    }
                    jy9Var2.B(bpyVar2, null, (Function0) obj4, o7lVarC2, null, false, false, null, 0, 0, wceVar3, 48, 4080);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                liveShareExpiringLinkDialog.g0((rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ jsi(LiveShareExpiringLinkDialog liveShareExpiringLinkDialog, int i, byte b) {
        this.b = b;
        this.c = liveShareExpiringLinkDialog;
    }
}
