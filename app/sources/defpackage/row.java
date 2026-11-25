package defpackage;

import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class row implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ row(tfg tfgVar, cpy cpyVar, Function1 function1, Function0 function0, Function1 function2, Function0 function3, int i) {
        this.b = (byte) 1;
        this.e = tfgVar;
        this.f = cpyVar;
        this.c = function1;
        this.d = function0;
        this.g = function2;
        this.h = function3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        byte b = this.b;
        Object obj4 = this.c;
        Object obj5 = this.h;
        Object obj6 = this.d;
        Object obj7 = this.g;
        Object obj8 = this.f;
        Object obj9 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                t2j.x((apy) obj9, (xow) obj8, (i1r) obj7, (Function0) obj6, (o7l) obj5, (Function1) obj4, (rk5) obj, p45.i0(24577));
                break;
            case 1:
                ((Integer) obj2).getClass();
                f6j.p((tfg) obj9, (cpy) obj8, (Function1) obj4, (Function0) obj6, (Function1) obj7, (Function0) obj5, (rk5) obj, p45.i0(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                r2j.g((fqx) obj9, (lp20) obj8, (onu) obj7, (Function0) obj6, (Function0) obj4, (o7l) obj5, (rk5) obj, p45.i0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((s2l) obj9).t((xje) obj8, (String) obj7, (x6d) obj6, (Set) obj5, (Function1) obj4, (rk5) obj, p45.i0(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                gfj.P((wb00) obj9, (Function1) obj4, (Function1) obj8, (Function0) obj6, (osy) obj7, (o7l) obj5, (rk5) obj, p45.i0(9));
                break;
            default:
                UserContentListActivity userContentListActivity = (UserContentListActivity) obj9;
                w5x w5xVar = (w5x) obj8;
                w5x w5xVar2 = (w5x) obj7;
                w5x w5xVar3 = (w5x) obj6;
                w5x w5xVar4 = (w5x) obj5;
                w5x w5xVar5 = (w5x) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = UserContentListActivity.Q;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    f020 f020Var = (f020) w5xVar.getValue();
                    tfg tfgVar = (tfg) w5xVar2.getValue();
                    iii iiiVar = (iii) w5xVar3.getValue();
                    efi efiVar = (efi) w5xVar4.getValue();
                    Object onBackPressedDispatcher = userContentListActivity.getOnBackPressedDispatcher();
                    boolean zJ = wceVar.j(onBackPressedDispatcher);
                    Object objO0 = wceVar.o0();
                    Object obj10 = qk5.a;
                    if (zJ || objO0 == obj10) {
                        Object ou00Var = new ou00(0, onBackPressedDispatcher, h4o.class, "onBackPressed", "onBackPressed()V", 0, (byte) 21);
                        wceVar.R0(ou00Var);
                        objO0 = ou00Var;
                    }
                    dfh dfhVar = (dfh) objO0;
                    Object objJ = userContentListActivity.J();
                    boolean zJ2 = wceVar.j(objJ);
                    Object objO1 = wceVar.o0();
                    if (zJ2 || objO1 == obj10) {
                        objO1 = new ou00(0, objJ, bw4.class, "shareList", "shareList()V", 0, (byte) 28);
                        wceVar.R0(objO1);
                    }
                    dfh dfhVar2 = (dfh) objO1;
                    Object objJ2 = userContentListActivity.J();
                    boolean zJ3 = wceVar.j(objJ2);
                    Object objO2 = wceVar.o0();
                    if (zJ3 || objO2 == obj10) {
                        objO2 = new js10(0, objJ2, bw4.class, "onAddCollaboratorsClicked", "onAddCollaboratorsClicked()V", 0, (byte) 2);
                        wceVar.R0(objO2);
                    }
                    dfh dfhVar3 = (dfh) objO2;
                    boolean zJ4 = wceVar.j(userContentListActivity);
                    Object objO3 = wceVar.o0();
                    if (zJ4 || objO3 == obj10) {
                        obj3 = obj10;
                        Object js10Var = new js10(0, userContentListActivity, UserContentListActivity.class, "onDeleteOrLeaveListClick", "onDeleteOrLeaveListClick()V", 0, (byte) 3);
                        wceVar.R0(js10Var);
                        objO3 = js10Var;
                    } else {
                        obj3 = obj10;
                    }
                    dfh dfhVar4 = (dfh) objO3;
                    Object objK = userContentListActivity.K();
                    boolean zJ5 = wceVar.j(objK);
                    Object objO4 = wceVar.o0();
                    if (zJ5 || objO4 == obj3) {
                        objO4 = new nu00(1, objK, b020.class, "selectSortStrategy", "selectSortStrategy(Lcom/alltrails/feature/saved/ui/viewstate/UserListDetailsSortStrategy;)V", 0, (byte) 17);
                        wceVar.R0(objO4);
                    }
                    dfh dfhVar5 = (dfh) objO4;
                    boolean zJ6 = wceVar.j(userContentListActivity);
                    Object objO5 = wceVar.o0();
                    if (zJ6 || objO5 == obj3) {
                        Object nu00Var = new nu00(1, userContentListActivity, UserContentListActivity.class, "navigateToMapDetails", "navigateToMapDetails(Lcom/alltrails/feature/saved/ui/viewstate/UserListItemViewState$Map;)V", 0, (byte) 18);
                        wceVar.R0(nu00Var);
                        objO5 = nu00Var;
                    }
                    dfh dfhVar6 = (dfh) objO5;
                    boolean zJ7 = wceVar.j(userContentListActivity);
                    Object objO6 = wceVar.o0();
                    if (zJ7 || objO6 == obj3) {
                        Object nu00Var2 = new nu00(1, userContentListActivity, UserContentListActivity.class, "navigateToActivityDetails", "navigateToActivityDetails(Lcom/alltrails/feature/saved/ui/viewstate/UserListItemViewState$Recording;)V", 0, (byte) 19);
                        wceVar.R0(nu00Var2);
                        objO6 = nu00Var2;
                    }
                    dfh dfhVar7 = (dfh) objO6;
                    Object objK2 = userContentListActivity.K();
                    boolean zJ8 = wceVar.j(objK2);
                    Object objO7 = wceVar.o0();
                    if (zJ8 || objO7 == obj3) {
                        objO7 = new js10(0, objK2, b020.class, "clearMapLayerDownloadDialog", "clearMapLayerDownloadDialog()V", 0, (byte) 4);
                        wceVar.R0(objO7);
                    }
                    dfh dfhVar8 = (dfh) objO7;
                    Object objK3 = userContentListActivity.K();
                    boolean zJ9 = wceVar.j(objK3);
                    Object objO8 = wceVar.o0();
                    if (zJ9 || objO8 == obj3) {
                        objO8 = new js10(0, objK3, b020.class, "retryLoadList", "retryLoadList()V", 0, (byte) 5);
                        wceVar.R0(objO8);
                    }
                    dfh dfhVar9 = (dfh) objO8;
                    Object objK4 = userContentListActivity.K();
                    boolean zJ10 = wceVar.j(objK4);
                    Object objO9 = wceVar.o0();
                    if (zJ10 || objO9 == obj3) {
                        objO9 = new nu00(1, objK4, b020.class, "removeListItem", "removeListItem-9LaxrhE(J)V", 0, (byte) 15);
                        wceVar.R0(objO9);
                    }
                    dfh dfhVar10 = (dfh) objO9;
                    g1s g1sVar = userContentListActivity.J().x;
                    Object objJ3 = userContentListActivity.J();
                    boolean zJ11 = wceVar.j(objJ3);
                    Object objO10 = wceVar.o0();
                    if (zJ11 || objO10 == obj3) {
                        objO10 = new ou00(0, objJ3, bw4.class, "onCollaboratorBubbleStackClick", "onCollaboratorBubbleStackClick()V", 0, (byte) 22);
                        wceVar.R0(objO10);
                    }
                    dfh dfhVar11 = (dfh) objO10;
                    boolean zJ12 = wceVar.j(userContentListActivity);
                    Object objO11 = wceVar.o0();
                    if (zJ12 || objO11 == obj3) {
                        Object ou00Var2 = new ou00(0, userContentListActivity, UserContentListActivity.class, "navigateToListMap", "navigateToListMap()V", 0, (byte) 23);
                        wceVar.R0(ou00Var2);
                        objO11 = ou00Var2;
                    }
                    dfh dfhVar12 = (dfh) objO11;
                    Object objK5 = userContentListActivity.K();
                    boolean zJ13 = wceVar.j(objK5);
                    Object objO12 = wceVar.o0();
                    if (zJ13 || objO12 == obj3) {
                        objO12 = new mtw(2, objK5, b020.class, "onHighlightView", "onHighlightView(Lcom/alltrails/feature/saved/ui/viewstate/ListHighlightViewState;I)V", 0, (byte) 8);
                        wceVar.R0(objO12);
                    }
                    dfh dfhVar13 = (dfh) objO12;
                    Object objK6 = userContentListActivity.K();
                    boolean zJ14 = wceVar.j(objK6);
                    Object objO13 = wceVar.o0();
                    if (zJ14 || objO13 == obj3) {
                        objO13 = new mtw(2, objK6, b020.class, "onHighlightClick", "onHighlightClick(Lcom/alltrails/feature/saved/ui/viewstate/ListHighlightViewState;I)V", 0, (byte) 9);
                        wceVar.R0(objO13);
                    }
                    dfh dfhVar14 = (dfh) objO13;
                    Object objK7 = userContentListActivity.K();
                    boolean zJ15 = wceVar.j(objK7);
                    Object objO14 = wceVar.o0();
                    if (zJ15 || objO14 == obj3) {
                        objO14 = new mtw(2, objK7, b020.class, "dismissHighlight", "dismissHighlight(Lcom/alltrails/feature/saved/ui/viewstate/ListHighlightViewState;I)V", 0, (byte) 10);
                        wceVar.R0(objO14);
                    }
                    dfh dfhVar15 = (dfh) objO14;
                    Object objK8 = userContentListActivity.K();
                    boolean zJ16 = wceVar.j(objK8);
                    Object objO15 = wceVar.o0();
                    if (zJ16 || objO15 == obj3) {
                        objO15 = new ou00(0, objK8, b020.class, "dismissContextualSheet", "dismissContextualSheet()V", 0, (byte) 24);
                        wceVar.R0(objO15);
                    }
                    dfh dfhVar16 = (dfh) objO15;
                    Object objK9 = userContentListActivity.K();
                    boolean zJ17 = wceVar.j(objK9);
                    Object objO16 = wceVar.o0();
                    if (zJ17 || objO16 == obj3) {
                        objO16 = new ou00(0, objK9, b020.class, "onParkPassCtaClick", "onParkPassCtaClick()V", 0, (byte) 25);
                        wceVar.R0(objO16);
                    }
                    dfh dfhVar17 = (dfh) objO16;
                    Object objK10 = userContentListActivity.K();
                    boolean zJ18 = wceVar.j(objK10);
                    Object objO17 = wceVar.o0();
                    if (zJ18 || objO17 == obj3) {
                        objO17 = new ou00(0, objK10, b020.class, "onProgressTrackerHideClick", "onProgressTrackerHideClick()V", 0, (byte) 26);
                        wceVar.R0(objO17);
                    }
                    dfh dfhVar18 = (dfh) objO17;
                    Object objK11 = userContentListActivity.K();
                    boolean zJ19 = wceVar.j(objK11);
                    Object objO18 = wceVar.o0();
                    if (zJ19 || objO18 == obj3) {
                        objO18 = new ou00(0, objK11, b020.class, "onProgressTrackerShowClick", "onProgressTrackerShowClick()V", 0, (byte) 27);
                        wceVar.R0(objO18);
                    }
                    dfh dfhVar19 = (dfh) objO18;
                    Object objK12 = userContentListActivity.K();
                    boolean zJ20 = wceVar.j(objK12);
                    Object objO19 = wceVar.o0();
                    if (zJ20 || objO19 == obj3) {
                        objO19 = new nu00(1, objK12, b020.class, "onCompletionIconClick", "onCompletionIconClick(Lcom/alltrails/feature/saved/ui/viewstate/UserListItemViewState$Trail;)V", 0, (byte) 16);
                        wceVar.R0(objO19);
                    }
                    dfh dfhVar20 = (dfh) objO19;
                    Object objK13 = userContentListActivity.K();
                    boolean zJ21 = wceVar.j(objK13);
                    Object objO20 = wceVar.o0();
                    if (zJ21 || objO20 == obj3) {
                        objO20 = new ou00(0, objK13, b020.class, "onCompletionUndoClick", "onCompletionUndoClick()V", 0, (byte) 29);
                        wceVar.R0(objO20);
                    }
                    dfh dfhVar21 = (dfh) objO20;
                    Object objK14 = userContentListActivity.K();
                    boolean zJ22 = wceVar.j(objK14);
                    Object objO21 = wceVar.o0();
                    if (zJ22 || objO21 == obj3) {
                        objO21 = new js10(0, objK14, b020.class, "onCompletionToastDismiss", "onCompletionToastDismiss()V", 0, (byte) 0);
                        wceVar.R0(objO21);
                    }
                    dfh dfhVar22 = (dfh) objO21;
                    Object objK15 = userContentListActivity.K();
                    boolean zJ23 = wceVar.j(objK15);
                    Object objO22 = wceVar.o0();
                    if (zJ23 || objO22 == obj3) {
                        objO22 = new js10(0, objK15, b020.class, "dismissCompletionSheet", "dismissCompletionSheet()V", 0, (byte) 1);
                        wceVar.R0(objO22);
                    }
                    dfh dfhVar23 = (dfh) objO22;
                    boolean zBooleanValue = ((Boolean) w5xVar5.getValue()).booleanValue();
                    Function0 function0 = (Function0) dfhVar;
                    Function0 function1 = (Function0) dfhVar2;
                    Function0 function2 = (Function0) dfhVar3;
                    boolean zJ24 = wceVar.j(userContentListActivity);
                    Object objO23 = wceVar.o0();
                    if (zJ24 || objO23 == obj3) {
                        objO23 = new bs10(userContentListActivity, (byte) 0);
                        wceVar.R0(objO23);
                    }
                    Function0 function3 = (Function0) objO23;
                    Function0 function4 = (Function0) dfhVar4;
                    Function1 function5 = (Function1) dfhVar5;
                    boolean zJ25 = wceVar.j(userContentListActivity);
                    Object objO24 = wceVar.o0();
                    if (zJ25 || objO24 == obj3) {
                        objO24 = new yr10(userContentListActivity, (byte) 1);
                        wceVar.R0(objO24);
                    }
                    Function1 function6 = (Function1) objO24;
                    Function2 function7 = (Function2) dfhVar13;
                    Function2 function8 = (Function2) dfhVar14;
                    Function2 function9 = (Function2) dfhVar15;
                    Function0 function10 = (Function0) dfhVar16;
                    Function0 function11 = (Function0) dfhVar17;
                    Function0 function12 = (Function0) dfhVar18;
                    Function0 function13 = (Function0) dfhVar19;
                    Function1 function14 = (Function1) dfhVar20;
                    Function0 function15 = (Function0) dfhVar21;
                    Function0 function16 = (Function0) dfhVar22;
                    Function0 function17 = (Function0) dfhVar23;
                    Function0 function18 = (Function0) dfhVar8;
                    boolean zJ26 = wceVar.j(userContentListActivity);
                    Object objO25 = wceVar.o0();
                    if (zJ26 || objO25 == obj3) {
                        objO25 = new bs10(userContentListActivity, (byte) 1);
                        wceVar.R0(objO25);
                    }
                    Function0 function19 = (Function0) objO25;
                    Function0 function20 = (Function0) dfhVar9;
                    Function1 function21 = (Function1) dfhVar10;
                    Function0 function22 = (Function0) dfhVar12;
                    boolean zJ27 = wceVar.j(userContentListActivity);
                    Object objO26 = wceVar.o0();
                    if (zJ27 || objO26 == obj3) {
                        objO26 = new yr10(userContentListActivity, (byte) 3);
                        wceVar.R0(objO26);
                    }
                    fz10.p(f020Var, tfgVar, iiiVar, efiVar, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, function19, function20, function21, function22, (Function1) objO26, (Function1) dfhVar6, (Function1) dfhVar7, g1sVar, null, (Function0) dfhVar11, zBooleanValue, wceVar, 0, 0, 0, 1);
                    userContentListActivity.H((f020) w5xVar.getValue(), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ row(fqx fqxVar, lp20 lp20Var, onu onuVar, Function0 function0, Function0 function1, o7l o7lVar, int i) {
        this.b = (byte) 2;
        this.e = fqxVar;
        this.f = lp20Var;
        this.g = onuVar;
        this.d = function0;
        this.c = function1;
        this.h = o7lVar;
    }

    public /* synthetic */ row(wb00 wb00Var, Function1 function1, Function1 function2, Function0 function0, osy osyVar, o7l o7lVar, int i) {
        this.b = (byte) 4;
        this.e = wb00Var;
        this.c = function1;
        this.f = function2;
        this.d = function0;
        this.g = osyVar;
        this.h = o7lVar;
    }

    public /* synthetic */ row(UserContentListActivity userContentListActivity, uhl uhlVar, uhl uhlVar2, uhl uhlVar3, uhl uhlVar4, uhl uhlVar5) {
        this.b = (byte) 5;
        this.e = userContentListActivity;
        this.f = uhlVar;
        this.g = uhlVar2;
        this.d = uhlVar3;
        this.h = uhlVar4;
        this.c = uhlVar5;
    }

    public /* synthetic */ row(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Function1 function1, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.d = obj4;
        this.h = obj5;
        this.c = function1;
    }
}
