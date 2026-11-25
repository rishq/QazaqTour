package com.alltrails.alltrails.ui.user;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.BaseFragment;
import com.alltrails.alltrails.ui.user.CalorieInfoFragment;
import com.alltrails.denali.view.DenaliButtonPrimaryMedium;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.android.material.datepicker.a;
import com.google.android.material.datepicker.g;
import com.google.android.material.textfield.TextInputEditText;
import defpackage.a1z;
import defpackage.ba20;
import defpackage.evg;
import defpackage.g0r;
import defpackage.gq3;
import defpackage.hug;
import defpackage.in3;
import defpackage.jz4;
import defpackage.ln1;
import defpackage.mk1;
import defpackage.myh;
import defpackage.oug;
import defpackage.pcz;
import defpackage.pe;
import defpackage.pvd;
import defpackage.qin;
import defpackage.qx3;
import defpackage.rr4;
import defpackage.rx3;
import defpackage.tvu;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vx3;
import defpackage.w52;
import defpackage.wq10;
import defpackage.wx3;
import defpackage.x3h;
import defpackage.xb;
import io.netty.handler.codec.http.HttpConstants;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/alltrails/alltrails/ui/user/CalorieInfoFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "<init>", "()V", "evg", "vx3", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CalorieInfoFragment extends BaseFragment {
    public static final DateFormat q;
    public pcz f;
    public ba20 g;
    public g0r h;
    public final v2y i = myh.b(new in3(this, (byte) 2));
    public pvd j;
    public final x3h[] k;
    public final vx3 l;
    public final vx3 m;
    public final vx3 n;
    public final vx3 o;
    public wq10 p;

    static {
        new evg();
        q = DateFormat.getDateInstance(1);
    }

    public CalorieInfoFragment() {
        x3h[] x3hVarArr = {new x3h("unspecified", Double.valueOf(-1.0d))};
        this.k = x3hVarArr;
        IntRange intRange = new IntRange(100, 299, 1);
        ArrayList arrayList = new ArrayList(jz4.q(10, intRange));
        Iterator it = intRange.iterator();
        while (((oug) it).d) {
            int iNextInt = ((hug) it).nextInt();
            arrayList.add(new x3h(rr4.h(iNextInt, " cm"), Double.valueOf(iNextInt)));
        }
        this.l = new vx3((x3h[]) w52.b0(x3hVarArr, arrayList).toArray(new x3h[0]), 169.0d, new gq3((byte) 10), new gq3((byte) 10), new gq3((byte) 11));
        x3h[] x3hVarArr2 = this.k;
        IntRange intRange2 = new IntRange(36, 119, 1);
        ArrayList arrayList2 = new ArrayList(jz4.q(10, intRange2));
        Iterator it2 = intRange2.iterator();
        while (((oug) it2).d) {
            int iNextInt2 = ((hug) it2).nextInt();
            arrayList2.add(new x3h((iNextInt2 / 12) + "' " + (iNextInt2 % 12) + "\"", Double.valueOf(iNextInt2)));
        }
        this.m = new vx3((x3h[]) w52.b0(x3hVarArr2, arrayList2).toArray(new x3h[0]), 67.0d, new gq3((byte) 12), new gq3(HttpConstants.CR), new gq3((byte) 14));
        x3h[] x3hVarArr3 = this.k;
        IntRange intRange3 = new IntRange(23, 407, 1);
        ArrayList arrayList3 = new ArrayList(jz4.q(10, intRange3));
        Iterator it3 = intRange3.iterator();
        while (((oug) it3).d) {
            int iNextInt3 = ((hug) it3).nextInt();
            arrayList3.add(new x3h(rr4.h(iNextInt3, " kg"), Double.valueOf(iNextInt3)));
        }
        this.n = new vx3((x3h[]) w52.b0(x3hVarArr3, arrayList3).toArray(new x3h[0]), 82.0d, new gq3((byte) 10), new gq3((byte) 10), new gq3((byte) 5));
        x3h[] x3hVarArr4 = this.k;
        IntRange intRange4 = new IntRange(50, 899, 1);
        ArrayList arrayList4 = new ArrayList(jz4.q(10, intRange4));
        Iterator it4 = intRange4.iterator();
        while (((oug) it4).d) {
            int iNextInt4 = ((hug) it4).nextInt();
            arrayList4.add(new x3h(rr4.h(iNextInt4, " lbs"), Double.valueOf(iNextInt4)));
        }
        this.o = new vx3((x3h[]) w52.b0(x3hVarArr4, arrayList4).toArray(new x3h[0]), 180.0d, new gq3((byte) 7), new gq3((byte) 8), new gq3((byte) 9));
    }

    public static int b0(x3h[] x3hVarArr, double d) {
        List listB0 = CollectionsKt.B0(w52.c0(x3hVarArr), new wx3(d));
        ArrayList arrayList = new ArrayList(jz4.q(10, listB0));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((IndexedValue) it.next()).a));
        }
        return ((Number) CollectionsKt.U(arrayList)).intValue();
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final void a0(boolean z) {
        wq10 wq10Var = this.p;
        qx3 calorieInfo = wq10Var != null ? wq10Var.getCalorieInfo() : null;
        Pair pair = c0().e() ? new Pair(this.l, this.n) : new Pair(this.m, this.o);
        vx3 vx3Var = (vx3) pair.b;
        vx3 vx3Var2 = (vx3) pair.c;
        if (calorieInfo == null) {
            pvd pvdVar = this.j;
            if (pvdVar != null) {
                ((TextInputEditText) pvdVar.d).setText("");
            }
            pvd pvdVar2 = this.j;
            if (pvdVar2 != null) {
                ((TextInputEditText) pvdVar2.e).setText("");
            }
            pvd pvdVar3 = this.j;
            if (pvdVar3 != null) {
                ((TextInputEditText) pvdVar3.c).setText("");
                return;
            }
            return;
        }
        Double heightDoubleCM = calorieInfo.getHeightDoubleCM();
        pvd pvdVar4 = this.j;
        if (heightDoubleCM != null) {
            if (pvdVar4 != null) {
                ((TextInputEditText) pvdVar4.d).setText(vx3Var.a(heightDoubleCM.doubleValue()));
            }
        } else if (pvdVar4 != null) {
            ((TextInputEditText) pvdVar4.d).setText("");
        }
        Double weightDoubleKG = calorieInfo.getWeightDoubleKG();
        pvd pvdVar5 = this.j;
        if (weightDoubleKG != null) {
            if (pvdVar5 != null) {
                ((TextInputEditText) pvdVar5.e).setText(vx3Var2.a(weightDoubleKG.doubleValue()));
            }
        } else if (pvdVar5 != null) {
            ((TextInputEditText) pvdVar5.e).setText("");
        }
        Date birthdayDate = calorieInfo.getBirthdayDate();
        pvd pvdVar6 = this.j;
        if (birthdayDate != null) {
            if (pvdVar6 != null) {
                ((TextInputEditText) pvdVar6.c).setText(q.format(birthdayDate));
            }
        } else if (pvdVar6 != null) {
            ((TextInputEditText) pvdVar6.c).setText("");
        }
        pvd pvdVar7 = this.j;
        if (pvdVar7 != null) {
            DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) pvdVar7.g;
            denaliButtonPrimaryMedium.setEnabled(denaliButtonPrimaryMedium.isEnabled() || z);
        }
    }

    public final g0r c0() {
        g0r g0rVar = this.h;
        if (g0rVar != null) {
            return g0rVar;
        }
        Intrinsics.l("preferencesManager");
        throw null;
    }

    public final void d0() {
        ba20 ba20Var = this.g;
        if (ba20Var != null) {
            ut3.l0(ln1.D0(ba20Var.c0(ba20Var.u.k.p()).E(tvu.a).w(tvu.e), "CalorieInfoFragment", null, null, new rx3(this, (byte) 0), 6), this);
        } else {
            Intrinsics.l("userWorker");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.getClass();
        menuInflater.getClass();
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.save_menu_item, menu);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        pvd pvdVarB = pvd.b(layoutInflater, viewGroup);
        a1z a1zVar = (a1z) pvdVarB.h;
        v2y v2yVar = this.i;
        if (((Boolean) v2yVar.getValue()).booleanValue()) {
            q activity = getActivity();
            mk1 mk1Var = activity instanceof mk1 ? (mk1) activity : null;
            if (mk1Var != null) {
                mk1Var.setSupportActionBar(a1zVar.s);
                xb supportActionBar = mk1Var.getSupportActionBar();
                if (supportActionBar != null) {
                    supportActionBar.q(true);
                }
            }
            a1zVar.s.setTitle(getString(R.string.calorie_info_title));
            a1zVar.d.setVisibility(0);
            pvdVarB.f.setVisibility(0);
        }
        this.j = pvdVarB;
        setHasOptionsMenu(!((Boolean) v2yVar.getValue()).booleanValue());
        pvd pvdVar = this.j;
        if (pvdVar != null) {
            return pvdVar.a();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != R.id.menu_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        d0();
        return true;
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        pvd pvdVar = this.j;
        if (pvdVar != null) {
            ((TextInputEditText) pvdVar.d).setOnClickListener(null);
            ((TextInputEditText) pvdVar.e).setOnClickListener(null);
            ((TextInputEditText) pvdVar.c).setOnClickListener(null);
            ((DenaliButtonPrimaryMedium) pvdVar.g).setOnClickListener(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        final byte b = 1;
        final byte b2 = 0;
        if (this.p == null) {
            ba20 ba20Var = this.g;
            if (ba20Var == null) {
                Intrinsics.l("userWorker");
                throw null;
            }
            ut3.l0(ln1.D0(new qin(ba20Var.c0(ba20Var.u.k.p()).E(tvu.a).w(tvu.e), new pe(new gq3((byte) 6), (byte) 25), (byte) 0), "CalorieInfoFragment", null, null, new rx3(this, (byte) 1), 6), this);
        }
        pvd pvdVar = this.j;
        if (pvdVar != null) {
            ((TextInputEditText) pvdVar.d).setOnClickListener(new View.OnClickListener(this) { // from class: sx3
                public final /* synthetic */ CalorieInfoFragment c;

                {
                    this.c = this;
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
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qx3 calorieInfo;
                    qx3 calorieInfo2;
                    Calendar calendar;
                    qx3 calorieInfo3;
                    byte b3 = b2;
                    Double heightDoubleCM = null;
                    birthdayDate = null;
                    Date birthdayDate = null;
                    weightDoubleKG = null;
                    Double weightDoubleKG = null;
                    heightDoubleCM = null;
                    final byte b4 = 0;
                    final CalorieInfoFragment calorieInfoFragment = this.c;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            DateFormat dateFormat = CalorieInfoFragment.q;
                            final vx3 vx3Var = calorieInfoFragment.c0().e() ? calorieInfoFragment.l : calorieInfoFragment.m;
                            wq10 wq10Var = calorieInfoFragment.p;
                            if (wq10Var != null && (calorieInfo = wq10Var.getCalorieInfo()) != null) {
                                heightDoubleCM = calorieInfo.getHeightDoubleCM();
                            }
                            int iB0 = CalorieInfoFragment.b0(vx3Var.a, heightDoubleCM != null ? ((Number) vx3Var.d.invoke(heightDoubleCM)).doubleValue() : vx3Var.b);
                            blk blkVar = new blk(calorieInfoFragment.requireContext());
                            blkVar.m(R.string.calorie_info_height);
                            blk blkVarK = blkVar.k(new n00(b5));
                            x3h[] x3hVarArr = vx3Var.a;
                            ArrayList arrayList = new ArrayList(x3hVarArr.length);
                            for (x3h x3hVar : x3hVarArr) {
                                arrayList.add(x3hVar.b);
                            }
                            blkVarK.l((CharSequence[]) arrayList.toArray(new String[0]), iB0, new DialogInterface.OnClickListener() { // from class: tx3
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    boolean z = false;
                                    vx3 vx3Var2 = vx3Var;
                                    CalorieInfoFragment calorieInfoFragment2 = calorieInfoFragment;
                                    switch (b6) {
                                        case 0:
                                            DateFormat dateFormat2 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar2 = vx3Var2.a[i];
                                            vx3 vx3Var3 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.n : calorieInfoFragment2.o;
                                            wq10 wq10Var2 = calorieInfoFragment2.p;
                                            if (wq10Var2 != null) {
                                                qx3 calorieInfo4 = wq10Var2.getCalorieInfo();
                                                if (calorieInfo4 == null) {
                                                    calorieInfo4 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var2.setCalorieInfo(calorieInfo4);
                                                Function1 function1 = vx3Var3.c;
                                                Object obj = x3hVar2.c;
                                                Double d = obj instanceof Double ? (Double) obj : null;
                                                double dDoubleValue = ((Number) function1.invoke(Double.valueOf(d != null ? d.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo5 = wq10Var2.getCalorieInfo();
                                                Double weightDoubleKG2 = calorieInfo5 != null ? calorieInfo5.getWeightDoubleKG() : null;
                                                if (weightDoubleKG2 != null && dDoubleValue == weightDoubleKG2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z2 = !z;
                                                if (dDoubleValue < 0.0d) {
                                                    qx3 calorieInfo6 = wq10Var2.getCalorieInfo();
                                                    if (calorieInfo6 != null) {
                                                        calorieInfo6.setWeightDoubleKG(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo7 = wq10Var2.getCalorieInfo();
                                                    if (calorieInfo7 != null) {
                                                        calorieInfo7.setWeightDoubleKG(Double.valueOf(dDoubleValue));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z2);
                                                break;
                                            }
                                            break;
                                        default:
                                            DateFormat dateFormat3 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar3 = vx3Var2.a[i];
                                            vx3 vx3Var4 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.l : calorieInfoFragment2.m;
                                            wq10 wq10Var3 = calorieInfoFragment2.p;
                                            if (wq10Var3 != null) {
                                                qx3 calorieInfo8 = wq10Var3.getCalorieInfo();
                                                if (calorieInfo8 == null) {
                                                    calorieInfo8 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var3.setCalorieInfo(calorieInfo8);
                                                Function1 function2 = vx3Var4.c;
                                                Object obj2 = x3hVar3.c;
                                                Double d2 = obj2 instanceof Double ? (Double) obj2 : null;
                                                double dDoubleValue2 = ((Number) function2.invoke(Double.valueOf(d2 != null ? d2.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo9 = wq10Var3.getCalorieInfo();
                                                Double heightDoubleCM2 = calorieInfo9 != null ? calorieInfo9.getHeightDoubleCM() : null;
                                                if (heightDoubleCM2 != null && dDoubleValue2 == heightDoubleCM2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z3 = !z;
                                                if (dDoubleValue2 < 0.0d) {
                                                    qx3 calorieInfo10 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo10 != null) {
                                                        calorieInfo10.setHeightDoubleCM(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo11 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo11 != null) {
                                                        calorieInfo11.setHeightDoubleCM(Double.valueOf(dDoubleValue2));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z3);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            blkVarK.j();
                            break;
                        case 1:
                            DateFormat dateFormat2 = CalorieInfoFragment.q;
                            final vx3 vx3Var2 = calorieInfoFragment.c0().e() ? calorieInfoFragment.n : calorieInfoFragment.o;
                            wq10 wq10Var2 = calorieInfoFragment.p;
                            if (wq10Var2 != null && (calorieInfo2 = wq10Var2.getCalorieInfo()) != null) {
                                weightDoubleKG = calorieInfo2.getWeightDoubleKG();
                            }
                            int iB1 = CalorieInfoFragment.b0(vx3Var2.a, weightDoubleKG != null ? ((Number) vx3Var2.d.invoke(weightDoubleKG)).doubleValue() : vx3Var2.b);
                            blk blkVar2 = new blk(calorieInfoFragment.requireContext());
                            blkVar2.m(R.string.calorie_info_weight);
                            blk blkVarK2 = blkVar2.k(new n00(b5));
                            x3h[] x3hVarArr2 = vx3Var2.a;
                            ArrayList arrayList2 = new ArrayList(x3hVarArr2.length);
                            for (x3h x3hVar2 : x3hVarArr2) {
                                arrayList2.add(x3hVar2.b);
                            }
                            blkVarK2.l((CharSequence[]) arrayList2.toArray(new String[0]), iB1, new DialogInterface.OnClickListener() { // from class: tx3
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    boolean z = false;
                                    vx3 vx3Var3 = vx3Var2;
                                    CalorieInfoFragment calorieInfoFragment2 = calorieInfoFragment;
                                    switch (b6) {
                                        case 0:
                                            DateFormat dateFormat3 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar3 = vx3Var3.a[i];
                                            vx3 vx3Var4 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.n : calorieInfoFragment2.o;
                                            wq10 wq10Var3 = calorieInfoFragment2.p;
                                            if (wq10Var3 != null) {
                                                qx3 calorieInfo4 = wq10Var3.getCalorieInfo();
                                                if (calorieInfo4 == null) {
                                                    calorieInfo4 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var3.setCalorieInfo(calorieInfo4);
                                                Function1 function1 = vx3Var4.c;
                                                Object obj = x3hVar3.c;
                                                Double d = obj instanceof Double ? (Double) obj : null;
                                                double dDoubleValue = ((Number) function1.invoke(Double.valueOf(d != null ? d.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo5 = wq10Var3.getCalorieInfo();
                                                Double weightDoubleKG2 = calorieInfo5 != null ? calorieInfo5.getWeightDoubleKG() : null;
                                                if (weightDoubleKG2 != null && dDoubleValue == weightDoubleKG2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z2 = !z;
                                                if (dDoubleValue < 0.0d) {
                                                    qx3 calorieInfo6 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo6 != null) {
                                                        calorieInfo6.setWeightDoubleKG(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo7 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo7 != null) {
                                                        calorieInfo7.setWeightDoubleKG(Double.valueOf(dDoubleValue));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z2);
                                                break;
                                            }
                                            break;
                                        default:
                                            DateFormat dateFormat4 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar4 = vx3Var3.a[i];
                                            vx3 vx3Var5 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.l : calorieInfoFragment2.m;
                                            wq10 wq10Var4 = calorieInfoFragment2.p;
                                            if (wq10Var4 != null) {
                                                qx3 calorieInfo8 = wq10Var4.getCalorieInfo();
                                                if (calorieInfo8 == null) {
                                                    calorieInfo8 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var4.setCalorieInfo(calorieInfo8);
                                                Function1 function2 = vx3Var5.c;
                                                Object obj2 = x3hVar4.c;
                                                Double d2 = obj2 instanceof Double ? (Double) obj2 : null;
                                                double dDoubleValue2 = ((Number) function2.invoke(Double.valueOf(d2 != null ? d2.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo9 = wq10Var4.getCalorieInfo();
                                                Double heightDoubleCM2 = calorieInfo9 != null ? calorieInfo9.getHeightDoubleCM() : null;
                                                if (heightDoubleCM2 != null && dDoubleValue2 == heightDoubleCM2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z3 = !z;
                                                if (dDoubleValue2 < 0.0d) {
                                                    qx3 calorieInfo10 = wq10Var4.getCalorieInfo();
                                                    if (calorieInfo10 != null) {
                                                        calorieInfo10.setHeightDoubleCM(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo11 = wq10Var4.getCalorieInfo();
                                                    if (calorieInfo11 != null) {
                                                        calorieInfo11.setHeightDoubleCM(Double.valueOf(dDoubleValue2));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z3);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            blkVarK2.j();
                            break;
                        case 2:
                            DateFormat dateFormat3 = CalorieInfoFragment.q;
                            wq10 wq10Var3 = calorieInfoFragment.p;
                            if (wq10Var3 != null && (calorieInfo3 = wq10Var3.getCalorieInfo()) != null) {
                                birthdayDate = calorieInfo3.getBirthdayDate();
                            }
                            if (birthdayDate != null) {
                                calendar = Calendar.getInstance();
                                calendar.setTime(birthdayDate);
                            } else {
                                calendar = Calendar.getInstance();
                                calendar.add(1, -26);
                                calendar.set(2, 5);
                                calendar.set(5, 15);
                            }
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.add(1, -13);
                            g gVar = new g(new SingleDateSelector());
                            a aVar = new a();
                            aVar.b = calendar2.getTimeInMillis();
                            gVar.c = aVar.a();
                            gVar.g = Long.valueOf(calendar.getTimeInMillis());
                            gVar.e = "";
                            gVar.d = 0;
                            gVar.b = R.style.Denali_MaterialCalendar;
                            gVar.f = R.string.cancel;
                            MaterialDatePicker materialDatePickerA = gVar.a();
                            materialDatePickerA.r.add(new ux3(new rx3(calorieInfoFragment, (byte) 2)));
                            materialDatePickerA.b0(calorieInfoFragment.getChildFragmentManager(), "");
                            break;
                        default:
                            DateFormat dateFormat4 = CalorieInfoFragment.q;
                            calorieInfoFragment.d0();
                            break;
                    }
                }
            });
            ((TextInputEditText) pvdVar.e).setOnClickListener(new View.OnClickListener(this) { // from class: sx3
                public final /* synthetic */ CalorieInfoFragment c;

                {
                    this.c = this;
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
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qx3 calorieInfo;
                    qx3 calorieInfo2;
                    Calendar calendar;
                    qx3 calorieInfo3;
                    byte b3 = b;
                    Double heightDoubleCM = null;
                    birthdayDate = null;
                    Date birthdayDate = null;
                    weightDoubleKG = null;
                    Double weightDoubleKG = null;
                    heightDoubleCM = null;
                    final byte b4 = 0;
                    final CalorieInfoFragment calorieInfoFragment = this.c;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            DateFormat dateFormat = CalorieInfoFragment.q;
                            final vx3 vx3Var = calorieInfoFragment.c0().e() ? calorieInfoFragment.l : calorieInfoFragment.m;
                            wq10 wq10Var = calorieInfoFragment.p;
                            if (wq10Var != null && (calorieInfo = wq10Var.getCalorieInfo()) != null) {
                                heightDoubleCM = calorieInfo.getHeightDoubleCM();
                            }
                            int iB0 = CalorieInfoFragment.b0(vx3Var.a, heightDoubleCM != null ? ((Number) vx3Var.d.invoke(heightDoubleCM)).doubleValue() : vx3Var.b);
                            blk blkVar = new blk(calorieInfoFragment.requireContext());
                            blkVar.m(R.string.calorie_info_height);
                            blk blkVarK = blkVar.k(new n00(b5));
                            x3h[] x3hVarArr = vx3Var.a;
                            ArrayList arrayList = new ArrayList(x3hVarArr.length);
                            for (x3h x3hVar : x3hVarArr) {
                                arrayList.add(x3hVar.b);
                            }
                            blkVarK.l((CharSequence[]) arrayList.toArray(new String[0]), iB0, new DialogInterface.OnClickListener() { // from class: tx3
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    boolean z = false;
                                    vx3 vx3Var3 = vx3Var;
                                    CalorieInfoFragment calorieInfoFragment2 = calorieInfoFragment;
                                    switch (b6) {
                                        case 0:
                                            DateFormat dateFormat3 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar3 = vx3Var3.a[i];
                                            vx3 vx3Var4 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.n : calorieInfoFragment2.o;
                                            wq10 wq10Var3 = calorieInfoFragment2.p;
                                            if (wq10Var3 != null) {
                                                qx3 calorieInfo4 = wq10Var3.getCalorieInfo();
                                                if (calorieInfo4 == null) {
                                                    calorieInfo4 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var3.setCalorieInfo(calorieInfo4);
                                                Function1 function1 = vx3Var4.c;
                                                Object obj = x3hVar3.c;
                                                Double d = obj instanceof Double ? (Double) obj : null;
                                                double dDoubleValue = ((Number) function1.invoke(Double.valueOf(d != null ? d.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo5 = wq10Var3.getCalorieInfo();
                                                Double weightDoubleKG2 = calorieInfo5 != null ? calorieInfo5.getWeightDoubleKG() : null;
                                                if (weightDoubleKG2 != null && dDoubleValue == weightDoubleKG2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z2 = !z;
                                                if (dDoubleValue < 0.0d) {
                                                    qx3 calorieInfo6 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo6 != null) {
                                                        calorieInfo6.setWeightDoubleKG(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo7 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo7 != null) {
                                                        calorieInfo7.setWeightDoubleKG(Double.valueOf(dDoubleValue));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z2);
                                                break;
                                            }
                                            break;
                                        default:
                                            DateFormat dateFormat4 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar4 = vx3Var3.a[i];
                                            vx3 vx3Var5 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.l : calorieInfoFragment2.m;
                                            wq10 wq10Var4 = calorieInfoFragment2.p;
                                            if (wq10Var4 != null) {
                                                qx3 calorieInfo8 = wq10Var4.getCalorieInfo();
                                                if (calorieInfo8 == null) {
                                                    calorieInfo8 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var4.setCalorieInfo(calorieInfo8);
                                                Function1 function2 = vx3Var5.c;
                                                Object obj2 = x3hVar4.c;
                                                Double d2 = obj2 instanceof Double ? (Double) obj2 : null;
                                                double dDoubleValue2 = ((Number) function2.invoke(Double.valueOf(d2 != null ? d2.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo9 = wq10Var4.getCalorieInfo();
                                                Double heightDoubleCM2 = calorieInfo9 != null ? calorieInfo9.getHeightDoubleCM() : null;
                                                if (heightDoubleCM2 != null && dDoubleValue2 == heightDoubleCM2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z3 = !z;
                                                if (dDoubleValue2 < 0.0d) {
                                                    qx3 calorieInfo10 = wq10Var4.getCalorieInfo();
                                                    if (calorieInfo10 != null) {
                                                        calorieInfo10.setHeightDoubleCM(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo11 = wq10Var4.getCalorieInfo();
                                                    if (calorieInfo11 != null) {
                                                        calorieInfo11.setHeightDoubleCM(Double.valueOf(dDoubleValue2));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z3);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            blkVarK.j();
                            break;
                        case 1:
                            DateFormat dateFormat2 = CalorieInfoFragment.q;
                            final vx3 vx3Var2 = calorieInfoFragment.c0().e() ? calorieInfoFragment.n : calorieInfoFragment.o;
                            wq10 wq10Var2 = calorieInfoFragment.p;
                            if (wq10Var2 != null && (calorieInfo2 = wq10Var2.getCalorieInfo()) != null) {
                                weightDoubleKG = calorieInfo2.getWeightDoubleKG();
                            }
                            int iB1 = CalorieInfoFragment.b0(vx3Var2.a, weightDoubleKG != null ? ((Number) vx3Var2.d.invoke(weightDoubleKG)).doubleValue() : vx3Var2.b);
                            blk blkVar2 = new blk(calorieInfoFragment.requireContext());
                            blkVar2.m(R.string.calorie_info_weight);
                            blk blkVarK2 = blkVar2.k(new n00(b5));
                            x3h[] x3hVarArr2 = vx3Var2.a;
                            ArrayList arrayList2 = new ArrayList(x3hVarArr2.length);
                            for (x3h x3hVar2 : x3hVarArr2) {
                                arrayList2.add(x3hVar2.b);
                            }
                            blkVarK2.l((CharSequence[]) arrayList2.toArray(new String[0]), iB1, new DialogInterface.OnClickListener() { // from class: tx3
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    boolean z = false;
                                    vx3 vx3Var3 = vx3Var2;
                                    CalorieInfoFragment calorieInfoFragment2 = calorieInfoFragment;
                                    switch (b6) {
                                        case 0:
                                            DateFormat dateFormat3 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar3 = vx3Var3.a[i];
                                            vx3 vx3Var4 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.n : calorieInfoFragment2.o;
                                            wq10 wq10Var3 = calorieInfoFragment2.p;
                                            if (wq10Var3 != null) {
                                                qx3 calorieInfo4 = wq10Var3.getCalorieInfo();
                                                if (calorieInfo4 == null) {
                                                    calorieInfo4 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var3.setCalorieInfo(calorieInfo4);
                                                Function1 function1 = vx3Var4.c;
                                                Object obj = x3hVar3.c;
                                                Double d = obj instanceof Double ? (Double) obj : null;
                                                double dDoubleValue = ((Number) function1.invoke(Double.valueOf(d != null ? d.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo5 = wq10Var3.getCalorieInfo();
                                                Double weightDoubleKG2 = calorieInfo5 != null ? calorieInfo5.getWeightDoubleKG() : null;
                                                if (weightDoubleKG2 != null && dDoubleValue == weightDoubleKG2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z2 = !z;
                                                if (dDoubleValue < 0.0d) {
                                                    qx3 calorieInfo6 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo6 != null) {
                                                        calorieInfo6.setWeightDoubleKG(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo7 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo7 != null) {
                                                        calorieInfo7.setWeightDoubleKG(Double.valueOf(dDoubleValue));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z2);
                                                break;
                                            }
                                            break;
                                        default:
                                            DateFormat dateFormat4 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar4 = vx3Var3.a[i];
                                            vx3 vx3Var5 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.l : calorieInfoFragment2.m;
                                            wq10 wq10Var4 = calorieInfoFragment2.p;
                                            if (wq10Var4 != null) {
                                                qx3 calorieInfo8 = wq10Var4.getCalorieInfo();
                                                if (calorieInfo8 == null) {
                                                    calorieInfo8 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var4.setCalorieInfo(calorieInfo8);
                                                Function1 function2 = vx3Var5.c;
                                                Object obj2 = x3hVar4.c;
                                                Double d2 = obj2 instanceof Double ? (Double) obj2 : null;
                                                double dDoubleValue2 = ((Number) function2.invoke(Double.valueOf(d2 != null ? d2.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo9 = wq10Var4.getCalorieInfo();
                                                Double heightDoubleCM2 = calorieInfo9 != null ? calorieInfo9.getHeightDoubleCM() : null;
                                                if (heightDoubleCM2 != null && dDoubleValue2 == heightDoubleCM2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z3 = !z;
                                                if (dDoubleValue2 < 0.0d) {
                                                    qx3 calorieInfo10 = wq10Var4.getCalorieInfo();
                                                    if (calorieInfo10 != null) {
                                                        calorieInfo10.setHeightDoubleCM(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo11 = wq10Var4.getCalorieInfo();
                                                    if (calorieInfo11 != null) {
                                                        calorieInfo11.setHeightDoubleCM(Double.valueOf(dDoubleValue2));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z3);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            blkVarK2.j();
                            break;
                        case 2:
                            DateFormat dateFormat3 = CalorieInfoFragment.q;
                            wq10 wq10Var3 = calorieInfoFragment.p;
                            if (wq10Var3 != null && (calorieInfo3 = wq10Var3.getCalorieInfo()) != null) {
                                birthdayDate = calorieInfo3.getBirthdayDate();
                            }
                            if (birthdayDate != null) {
                                calendar = Calendar.getInstance();
                                calendar.setTime(birthdayDate);
                            } else {
                                calendar = Calendar.getInstance();
                                calendar.add(1, -26);
                                calendar.set(2, 5);
                                calendar.set(5, 15);
                            }
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.add(1, -13);
                            g gVar = new g(new SingleDateSelector());
                            a aVar = new a();
                            aVar.b = calendar2.getTimeInMillis();
                            gVar.c = aVar.a();
                            gVar.g = Long.valueOf(calendar.getTimeInMillis());
                            gVar.e = "";
                            gVar.d = 0;
                            gVar.b = R.style.Denali_MaterialCalendar;
                            gVar.f = R.string.cancel;
                            MaterialDatePicker materialDatePickerA = gVar.a();
                            materialDatePickerA.r.add(new ux3(new rx3(calorieInfoFragment, (byte) 2)));
                            materialDatePickerA.b0(calorieInfoFragment.getChildFragmentManager(), "");
                            break;
                        default:
                            DateFormat dateFormat4 = CalorieInfoFragment.q;
                            calorieInfoFragment.d0();
                            break;
                    }
                }
            });
            final byte b3 = 2;
            ((TextInputEditText) pvdVar.c).setOnClickListener(new View.OnClickListener(this) { // from class: sx3
                public final /* synthetic */ CalorieInfoFragment c;

                {
                    this.c = this;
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
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qx3 calorieInfo;
                    qx3 calorieInfo2;
                    Calendar calendar;
                    qx3 calorieInfo3;
                    byte b4 = b3;
                    Double heightDoubleCM = null;
                    birthdayDate = null;
                    Date birthdayDate = null;
                    weightDoubleKG = null;
                    Double weightDoubleKG = null;
                    heightDoubleCM = null;
                    final byte b5 = 0;
                    final CalorieInfoFragment calorieInfoFragment = this.c;
                    final byte b6 = 1;
                    switch (b4) {
                        case 0:
                            DateFormat dateFormat = CalorieInfoFragment.q;
                            final vx3 vx3Var = calorieInfoFragment.c0().e() ? calorieInfoFragment.l : calorieInfoFragment.m;
                            wq10 wq10Var = calorieInfoFragment.p;
                            if (wq10Var != null && (calorieInfo = wq10Var.getCalorieInfo()) != null) {
                                heightDoubleCM = calorieInfo.getHeightDoubleCM();
                            }
                            int iB0 = CalorieInfoFragment.b0(vx3Var.a, heightDoubleCM != null ? ((Number) vx3Var.d.invoke(heightDoubleCM)).doubleValue() : vx3Var.b);
                            blk blkVar = new blk(calorieInfoFragment.requireContext());
                            blkVar.m(R.string.calorie_info_height);
                            blk blkVarK = blkVar.k(new n00(b6));
                            x3h[] x3hVarArr = vx3Var.a;
                            ArrayList arrayList = new ArrayList(x3hVarArr.length);
                            for (x3h x3hVar : x3hVarArr) {
                                arrayList.add(x3hVar.b);
                            }
                            blkVarK.l((CharSequence[]) arrayList.toArray(new String[0]), iB0, new DialogInterface.OnClickListener() { // from class: tx3
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b7 = b6;
                                    boolean z = false;
                                    vx3 vx3Var3 = vx3Var;
                                    CalorieInfoFragment calorieInfoFragment2 = calorieInfoFragment;
                                    switch (b7) {
                                        case 0:
                                            DateFormat dateFormat3 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar3 = vx3Var3.a[i];
                                            vx3 vx3Var4 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.n : calorieInfoFragment2.o;
                                            wq10 wq10Var3 = calorieInfoFragment2.p;
                                            if (wq10Var3 != null) {
                                                qx3 calorieInfo4 = wq10Var3.getCalorieInfo();
                                                if (calorieInfo4 == null) {
                                                    calorieInfo4 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var3.setCalorieInfo(calorieInfo4);
                                                Function1 function1 = vx3Var4.c;
                                                Object obj = x3hVar3.c;
                                                Double d = obj instanceof Double ? (Double) obj : null;
                                                double dDoubleValue = ((Number) function1.invoke(Double.valueOf(d != null ? d.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo5 = wq10Var3.getCalorieInfo();
                                                Double weightDoubleKG2 = calorieInfo5 != null ? calorieInfo5.getWeightDoubleKG() : null;
                                                if (weightDoubleKG2 != null && dDoubleValue == weightDoubleKG2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z2 = !z;
                                                if (dDoubleValue < 0.0d) {
                                                    qx3 calorieInfo6 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo6 != null) {
                                                        calorieInfo6.setWeightDoubleKG(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo7 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo7 != null) {
                                                        calorieInfo7.setWeightDoubleKG(Double.valueOf(dDoubleValue));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z2);
                                                break;
                                            }
                                            break;
                                        default:
                                            DateFormat dateFormat4 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar4 = vx3Var3.a[i];
                                            vx3 vx3Var5 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.l : calorieInfoFragment2.m;
                                            wq10 wq10Var4 = calorieInfoFragment2.p;
                                            if (wq10Var4 != null) {
                                                qx3 calorieInfo8 = wq10Var4.getCalorieInfo();
                                                if (calorieInfo8 == null) {
                                                    calorieInfo8 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var4.setCalorieInfo(calorieInfo8);
                                                Function1 function2 = vx3Var5.c;
                                                Object obj2 = x3hVar4.c;
                                                Double d2 = obj2 instanceof Double ? (Double) obj2 : null;
                                                double dDoubleValue2 = ((Number) function2.invoke(Double.valueOf(d2 != null ? d2.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo9 = wq10Var4.getCalorieInfo();
                                                Double heightDoubleCM2 = calorieInfo9 != null ? calorieInfo9.getHeightDoubleCM() : null;
                                                if (heightDoubleCM2 != null && dDoubleValue2 == heightDoubleCM2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z3 = !z;
                                                if (dDoubleValue2 < 0.0d) {
                                                    qx3 calorieInfo10 = wq10Var4.getCalorieInfo();
                                                    if (calorieInfo10 != null) {
                                                        calorieInfo10.setHeightDoubleCM(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo11 = wq10Var4.getCalorieInfo();
                                                    if (calorieInfo11 != null) {
                                                        calorieInfo11.setHeightDoubleCM(Double.valueOf(dDoubleValue2));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z3);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            blkVarK.j();
                            break;
                        case 1:
                            DateFormat dateFormat2 = CalorieInfoFragment.q;
                            final vx3 vx3Var2 = calorieInfoFragment.c0().e() ? calorieInfoFragment.n : calorieInfoFragment.o;
                            wq10 wq10Var2 = calorieInfoFragment.p;
                            if (wq10Var2 != null && (calorieInfo2 = wq10Var2.getCalorieInfo()) != null) {
                                weightDoubleKG = calorieInfo2.getWeightDoubleKG();
                            }
                            int iB1 = CalorieInfoFragment.b0(vx3Var2.a, weightDoubleKG != null ? ((Number) vx3Var2.d.invoke(weightDoubleKG)).doubleValue() : vx3Var2.b);
                            blk blkVar2 = new blk(calorieInfoFragment.requireContext());
                            blkVar2.m(R.string.calorie_info_weight);
                            blk blkVarK2 = blkVar2.k(new n00(b6));
                            x3h[] x3hVarArr2 = vx3Var2.a;
                            ArrayList arrayList2 = new ArrayList(x3hVarArr2.length);
                            for (x3h x3hVar2 : x3hVarArr2) {
                                arrayList2.add(x3hVar2.b);
                            }
                            blkVarK2.l((CharSequence[]) arrayList2.toArray(new String[0]), iB1, new DialogInterface.OnClickListener() { // from class: tx3
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b7 = b5;
                                    boolean z = false;
                                    vx3 vx3Var3 = vx3Var2;
                                    CalorieInfoFragment calorieInfoFragment2 = calorieInfoFragment;
                                    switch (b7) {
                                        case 0:
                                            DateFormat dateFormat3 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar3 = vx3Var3.a[i];
                                            vx3 vx3Var4 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.n : calorieInfoFragment2.o;
                                            wq10 wq10Var3 = calorieInfoFragment2.p;
                                            if (wq10Var3 != null) {
                                                qx3 calorieInfo4 = wq10Var3.getCalorieInfo();
                                                if (calorieInfo4 == null) {
                                                    calorieInfo4 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var3.setCalorieInfo(calorieInfo4);
                                                Function1 function1 = vx3Var4.c;
                                                Object obj = x3hVar3.c;
                                                Double d = obj instanceof Double ? (Double) obj : null;
                                                double dDoubleValue = ((Number) function1.invoke(Double.valueOf(d != null ? d.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo5 = wq10Var3.getCalorieInfo();
                                                Double weightDoubleKG2 = calorieInfo5 != null ? calorieInfo5.getWeightDoubleKG() : null;
                                                if (weightDoubleKG2 != null && dDoubleValue == weightDoubleKG2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z2 = !z;
                                                if (dDoubleValue < 0.0d) {
                                                    qx3 calorieInfo6 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo6 != null) {
                                                        calorieInfo6.setWeightDoubleKG(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo7 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo7 != null) {
                                                        calorieInfo7.setWeightDoubleKG(Double.valueOf(dDoubleValue));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z2);
                                                break;
                                            }
                                            break;
                                        default:
                                            DateFormat dateFormat4 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar4 = vx3Var3.a[i];
                                            vx3 vx3Var5 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.l : calorieInfoFragment2.m;
                                            wq10 wq10Var4 = calorieInfoFragment2.p;
                                            if (wq10Var4 != null) {
                                                qx3 calorieInfo8 = wq10Var4.getCalorieInfo();
                                                if (calorieInfo8 == null) {
                                                    calorieInfo8 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var4.setCalorieInfo(calorieInfo8);
                                                Function1 function2 = vx3Var5.c;
                                                Object obj2 = x3hVar4.c;
                                                Double d2 = obj2 instanceof Double ? (Double) obj2 : null;
                                                double dDoubleValue2 = ((Number) function2.invoke(Double.valueOf(d2 != null ? d2.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo9 = wq10Var4.getCalorieInfo();
                                                Double heightDoubleCM2 = calorieInfo9 != null ? calorieInfo9.getHeightDoubleCM() : null;
                                                if (heightDoubleCM2 != null && dDoubleValue2 == heightDoubleCM2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z3 = !z;
                                                if (dDoubleValue2 < 0.0d) {
                                                    qx3 calorieInfo10 = wq10Var4.getCalorieInfo();
                                                    if (calorieInfo10 != null) {
                                                        calorieInfo10.setHeightDoubleCM(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo11 = wq10Var4.getCalorieInfo();
                                                    if (calorieInfo11 != null) {
                                                        calorieInfo11.setHeightDoubleCM(Double.valueOf(dDoubleValue2));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z3);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            blkVarK2.j();
                            break;
                        case 2:
                            DateFormat dateFormat3 = CalorieInfoFragment.q;
                            wq10 wq10Var3 = calorieInfoFragment.p;
                            if (wq10Var3 != null && (calorieInfo3 = wq10Var3.getCalorieInfo()) != null) {
                                birthdayDate = calorieInfo3.getBirthdayDate();
                            }
                            if (birthdayDate != null) {
                                calendar = Calendar.getInstance();
                                calendar.setTime(birthdayDate);
                            } else {
                                calendar = Calendar.getInstance();
                                calendar.add(1, -26);
                                calendar.set(2, 5);
                                calendar.set(5, 15);
                            }
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.add(1, -13);
                            g gVar = new g(new SingleDateSelector());
                            a aVar = new a();
                            aVar.b = calendar2.getTimeInMillis();
                            gVar.c = aVar.a();
                            gVar.g = Long.valueOf(calendar.getTimeInMillis());
                            gVar.e = "";
                            gVar.d = 0;
                            gVar.b = R.style.Denali_MaterialCalendar;
                            gVar.f = R.string.cancel;
                            MaterialDatePicker materialDatePickerA = gVar.a();
                            materialDatePickerA.r.add(new ux3(new rx3(calorieInfoFragment, (byte) 2)));
                            materialDatePickerA.b0(calorieInfoFragment.getChildFragmentManager(), "");
                            break;
                        default:
                            DateFormat dateFormat4 = CalorieInfoFragment.q;
                            calorieInfoFragment.d0();
                            break;
                    }
                }
            });
            final byte b4 = 3;
            ((DenaliButtonPrimaryMedium) pvdVar.g).setOnClickListener(new View.OnClickListener(this) { // from class: sx3
                public final /* synthetic */ CalorieInfoFragment c;

                {
                    this.c = this;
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
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qx3 calorieInfo;
                    qx3 calorieInfo2;
                    Calendar calendar;
                    qx3 calorieInfo3;
                    byte b5 = b4;
                    Double heightDoubleCM = null;
                    birthdayDate = null;
                    Date birthdayDate = null;
                    weightDoubleKG = null;
                    Double weightDoubleKG = null;
                    heightDoubleCM = null;
                    final byte b6 = 0;
                    final CalorieInfoFragment calorieInfoFragment = this.c;
                    final byte b7 = 1;
                    switch (b5) {
                        case 0:
                            DateFormat dateFormat = CalorieInfoFragment.q;
                            final vx3 vx3Var = calorieInfoFragment.c0().e() ? calorieInfoFragment.l : calorieInfoFragment.m;
                            wq10 wq10Var = calorieInfoFragment.p;
                            if (wq10Var != null && (calorieInfo = wq10Var.getCalorieInfo()) != null) {
                                heightDoubleCM = calorieInfo.getHeightDoubleCM();
                            }
                            int iB0 = CalorieInfoFragment.b0(vx3Var.a, heightDoubleCM != null ? ((Number) vx3Var.d.invoke(heightDoubleCM)).doubleValue() : vx3Var.b);
                            blk blkVar = new blk(calorieInfoFragment.requireContext());
                            blkVar.m(R.string.calorie_info_height);
                            blk blkVarK = blkVar.k(new n00(b7));
                            x3h[] x3hVarArr = vx3Var.a;
                            ArrayList arrayList = new ArrayList(x3hVarArr.length);
                            for (x3h x3hVar : x3hVarArr) {
                                arrayList.add(x3hVar.b);
                            }
                            blkVarK.l((CharSequence[]) arrayList.toArray(new String[0]), iB0, new DialogInterface.OnClickListener() { // from class: tx3
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b8 = b7;
                                    boolean z = false;
                                    vx3 vx3Var3 = vx3Var;
                                    CalorieInfoFragment calorieInfoFragment2 = calorieInfoFragment;
                                    switch (b8) {
                                        case 0:
                                            DateFormat dateFormat3 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar3 = vx3Var3.a[i];
                                            vx3 vx3Var4 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.n : calorieInfoFragment2.o;
                                            wq10 wq10Var3 = calorieInfoFragment2.p;
                                            if (wq10Var3 != null) {
                                                qx3 calorieInfo4 = wq10Var3.getCalorieInfo();
                                                if (calorieInfo4 == null) {
                                                    calorieInfo4 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var3.setCalorieInfo(calorieInfo4);
                                                Function1 function1 = vx3Var4.c;
                                                Object obj = x3hVar3.c;
                                                Double d = obj instanceof Double ? (Double) obj : null;
                                                double dDoubleValue = ((Number) function1.invoke(Double.valueOf(d != null ? d.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo5 = wq10Var3.getCalorieInfo();
                                                Double weightDoubleKG2 = calorieInfo5 != null ? calorieInfo5.getWeightDoubleKG() : null;
                                                if (weightDoubleKG2 != null && dDoubleValue == weightDoubleKG2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z2 = !z;
                                                if (dDoubleValue < 0.0d) {
                                                    qx3 calorieInfo6 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo6 != null) {
                                                        calorieInfo6.setWeightDoubleKG(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo7 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo7 != null) {
                                                        calorieInfo7.setWeightDoubleKG(Double.valueOf(dDoubleValue));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z2);
                                                break;
                                            }
                                            break;
                                        default:
                                            DateFormat dateFormat4 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar4 = vx3Var3.a[i];
                                            vx3 vx3Var5 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.l : calorieInfoFragment2.m;
                                            wq10 wq10Var4 = calorieInfoFragment2.p;
                                            if (wq10Var4 != null) {
                                                qx3 calorieInfo8 = wq10Var4.getCalorieInfo();
                                                if (calorieInfo8 == null) {
                                                    calorieInfo8 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var4.setCalorieInfo(calorieInfo8);
                                                Function1 function2 = vx3Var5.c;
                                                Object obj2 = x3hVar4.c;
                                                Double d2 = obj2 instanceof Double ? (Double) obj2 : null;
                                                double dDoubleValue2 = ((Number) function2.invoke(Double.valueOf(d2 != null ? d2.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo9 = wq10Var4.getCalorieInfo();
                                                Double heightDoubleCM2 = calorieInfo9 != null ? calorieInfo9.getHeightDoubleCM() : null;
                                                if (heightDoubleCM2 != null && dDoubleValue2 == heightDoubleCM2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z3 = !z;
                                                if (dDoubleValue2 < 0.0d) {
                                                    qx3 calorieInfo10 = wq10Var4.getCalorieInfo();
                                                    if (calorieInfo10 != null) {
                                                        calorieInfo10.setHeightDoubleCM(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo11 = wq10Var4.getCalorieInfo();
                                                    if (calorieInfo11 != null) {
                                                        calorieInfo11.setHeightDoubleCM(Double.valueOf(dDoubleValue2));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z3);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            blkVarK.j();
                            break;
                        case 1:
                            DateFormat dateFormat2 = CalorieInfoFragment.q;
                            final vx3 vx3Var2 = calorieInfoFragment.c0().e() ? calorieInfoFragment.n : calorieInfoFragment.o;
                            wq10 wq10Var2 = calorieInfoFragment.p;
                            if (wq10Var2 != null && (calorieInfo2 = wq10Var2.getCalorieInfo()) != null) {
                                weightDoubleKG = calorieInfo2.getWeightDoubleKG();
                            }
                            int iB1 = CalorieInfoFragment.b0(vx3Var2.a, weightDoubleKG != null ? ((Number) vx3Var2.d.invoke(weightDoubleKG)).doubleValue() : vx3Var2.b);
                            blk blkVar2 = new blk(calorieInfoFragment.requireContext());
                            blkVar2.m(R.string.calorie_info_weight);
                            blk blkVarK2 = blkVar2.k(new n00(b7));
                            x3h[] x3hVarArr2 = vx3Var2.a;
                            ArrayList arrayList2 = new ArrayList(x3hVarArr2.length);
                            for (x3h x3hVar2 : x3hVarArr2) {
                                arrayList2.add(x3hVar2.b);
                            }
                            blkVarK2.l((CharSequence[]) arrayList2.toArray(new String[0]), iB1, new DialogInterface.OnClickListener() { // from class: tx3
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b8 = b6;
                                    boolean z = false;
                                    vx3 vx3Var3 = vx3Var2;
                                    CalorieInfoFragment calorieInfoFragment2 = calorieInfoFragment;
                                    switch (b8) {
                                        case 0:
                                            DateFormat dateFormat3 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar3 = vx3Var3.a[i];
                                            vx3 vx3Var4 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.n : calorieInfoFragment2.o;
                                            wq10 wq10Var3 = calorieInfoFragment2.p;
                                            if (wq10Var3 != null) {
                                                qx3 calorieInfo4 = wq10Var3.getCalorieInfo();
                                                if (calorieInfo4 == null) {
                                                    calorieInfo4 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var3.setCalorieInfo(calorieInfo4);
                                                Function1 function1 = vx3Var4.c;
                                                Object obj = x3hVar3.c;
                                                Double d = obj instanceof Double ? (Double) obj : null;
                                                double dDoubleValue = ((Number) function1.invoke(Double.valueOf(d != null ? d.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo5 = wq10Var3.getCalorieInfo();
                                                Double weightDoubleKG2 = calorieInfo5 != null ? calorieInfo5.getWeightDoubleKG() : null;
                                                if (weightDoubleKG2 != null && dDoubleValue == weightDoubleKG2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z2 = !z;
                                                if (dDoubleValue < 0.0d) {
                                                    qx3 calorieInfo6 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo6 != null) {
                                                        calorieInfo6.setWeightDoubleKG(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo7 = wq10Var3.getCalorieInfo();
                                                    if (calorieInfo7 != null) {
                                                        calorieInfo7.setWeightDoubleKG(Double.valueOf(dDoubleValue));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z2);
                                                break;
                                            }
                                            break;
                                        default:
                                            DateFormat dateFormat4 = CalorieInfoFragment.q;
                                            dialogInterface.dismiss();
                                            x3h x3hVar4 = vx3Var3.a[i];
                                            vx3 vx3Var5 = calorieInfoFragment2.c0().e() ? calorieInfoFragment2.l : calorieInfoFragment2.m;
                                            wq10 wq10Var4 = calorieInfoFragment2.p;
                                            if (wq10Var4 != null) {
                                                qx3 calorieInfo8 = wq10Var4.getCalorieInfo();
                                                if (calorieInfo8 == null) {
                                                    calorieInfo8 = new qx3(null, null, null, null, null);
                                                }
                                                wq10Var4.setCalorieInfo(calorieInfo8);
                                                Function1 function2 = vx3Var5.c;
                                                Object obj2 = x3hVar4.c;
                                                Double d2 = obj2 instanceof Double ? (Double) obj2 : null;
                                                double dDoubleValue2 = ((Number) function2.invoke(Double.valueOf(d2 != null ? d2.doubleValue() : -1.0d))).doubleValue();
                                                qx3 calorieInfo9 = wq10Var4.getCalorieInfo();
                                                Double heightDoubleCM2 = calorieInfo9 != null ? calorieInfo9.getHeightDoubleCM() : null;
                                                if (heightDoubleCM2 != null && dDoubleValue2 == heightDoubleCM2.doubleValue()) {
                                                    z = true;
                                                }
                                                boolean z3 = !z;
                                                if (dDoubleValue2 < 0.0d) {
                                                    qx3 calorieInfo10 = wq10Var4.getCalorieInfo();
                                                    if (calorieInfo10 != null) {
                                                        calorieInfo10.setHeightDoubleCM(null);
                                                    }
                                                } else {
                                                    qx3 calorieInfo11 = wq10Var4.getCalorieInfo();
                                                    if (calorieInfo11 != null) {
                                                        calorieInfo11.setHeightDoubleCM(Double.valueOf(dDoubleValue2));
                                                    }
                                                }
                                                calorieInfoFragment2.a0(z3);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            blkVarK2.j();
                            break;
                        case 2:
                            DateFormat dateFormat3 = CalorieInfoFragment.q;
                            wq10 wq10Var3 = calorieInfoFragment.p;
                            if (wq10Var3 != null && (calorieInfo3 = wq10Var3.getCalorieInfo()) != null) {
                                birthdayDate = calorieInfo3.getBirthdayDate();
                            }
                            if (birthdayDate != null) {
                                calendar = Calendar.getInstance();
                                calendar.setTime(birthdayDate);
                            } else {
                                calendar = Calendar.getInstance();
                                calendar.add(1, -26);
                                calendar.set(2, 5);
                                calendar.set(5, 15);
                            }
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.add(1, -13);
                            g gVar = new g(new SingleDateSelector());
                            a aVar = new a();
                            aVar.b = calendar2.getTimeInMillis();
                            gVar.c = aVar.a();
                            gVar.g = Long.valueOf(calendar.getTimeInMillis());
                            gVar.e = "";
                            gVar.d = 0;
                            gVar.b = R.style.Denali_MaterialCalendar;
                            gVar.f = R.string.cancel;
                            MaterialDatePicker materialDatePickerA = gVar.a();
                            materialDatePickerA.r.add(new ux3(new rx3(calorieInfoFragment, (byte) 2)));
                            materialDatePickerA.b0(calorieInfoFragment.getChildFragmentManager(), "");
                            break;
                        default:
                            DateFormat dateFormat4 = CalorieInfoFragment.q;
                            calorieInfoFragment.d0();
                            break;
                    }
                }
            });
        }
    }
}
