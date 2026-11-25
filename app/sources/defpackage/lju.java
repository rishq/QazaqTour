package defpackage;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.navigator.overflowmenu.settings.SettingsFragment;
import com.qazaqtour.saved.area.ui.SavedAreasFragment;
import com.qazaqtour.saved.parks.ui.SavedParksFragment;
import com.qazaqtour.saved.parks.ui.sort.SavedParksSortFragment;
import com.qazaqtour.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import com.qazaqtour.snackbar.SnackbarView;
import com.google.android.filament.View;
import java.io.BufferedInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lju implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lju(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        byte b = this.b;
        int i = 3;
        byte b2 = 0;
        Object[] objArr = 0;
        Object obj = this.c;
        switch (b) {
            case 0:
                gqu gquVar = ((mju) obj).d;
                if (gquVar == null) {
                    return null;
                }
                aaa.b.getClass();
                Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
                gquVar.a.f(bundleX);
                if (bundleX.isEmpty()) {
                    return null;
                }
                return bundleX;
            case 1:
                return ((SavedAreasFragment) obj).getViewModelFactory();
            case 2:
                return al6.u0(((s7c) obj).invoke());
            case 3:
                return ((SavedParksFragment) obj).getViewModelFactory();
            case 4:
                ((mmu) obj).T1();
                return Unit.a;
            case 5:
                el20 el20Var = ((SavedParksSortFragment) obj).s;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 6:
                e6x e6xVar = ((epu) ((iou) obj)).g;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, jpu.a((jpu) value, "", null, 5)));
                return Unit.a;
            case 7:
                trw trwVar = (trw) obj;
                if (trwVar != null) {
                    ((ou8) trwVar).a();
                }
                return Unit.a;
            case 8:
                View view = (View) obj;
                vbd vbdVar = ivu.K;
                view.getClass();
                return new uz4(view);
            case 9:
                return (BufferedInputStream) obj;
            case 10:
                czu czuVar = (czu) obj;
                u51 u51Var = (u51) yg8.u(czuVar, uqo.a);
                czuVar.B = u51Var;
                czuVar.C = u51Var != null ? u51Var.a() : null;
                return Unit.a;
            case 11:
                return Integer.valueOf(((zjo) obj).c.b.size());
            case 12:
                ((hsp) obj).e.set(true);
                return Unit.a;
            case 13:
                ((i2v) obj).M1();
                return Unit.a;
            case 14:
                ((z7b) obj).invoke();
                return Unit.a;
            case 15:
                ((z7b) obj).invoke();
                return Unit.a;
            case 16:
                return Integer.valueOf(((ConstraintLayout) ((b6v) obj).a.b).getResources().getDimensionPixelSize(R.dimen.homepage_search_suggestion_image_size));
            case 17:
                y3h y3hVar = (y3h) obj;
                ArrayList arrayList = new ArrayList();
                y3hVar.getClass();
                s3 s3Var = new s3(y3hVar, b2);
                int i2 = 0;
                while (s3Var.hasNext()) {
                    Object next = s3Var.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        iz4.p();
                        throw null;
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    if (!(((x9v) next) instanceof t9v) && i2 != 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        arrayList.add(numValueOf);
                    }
                    i2 = i3;
                }
                ArrayList<List> arrayListR0 = CollectionsKt.R0(arrayList, 2, 1, true);
                int i4 = 10;
                ArrayList<IntRange> arrayList2 = new ArrayList(jz4.q(10, arrayListR0));
                for (List list : arrayListR0) {
                    arrayList2.add(new IntRange(((Number) list.get(0)).intValue(), ((Number) (1 < list.size() ? list.get(1) : Integer.valueOf(y3hVar.d()))).intValue() - 1, 1));
                }
                Collection collectionT0 = y9a.b;
                for (IntRange intRange : arrayList2) {
                    int i5 = intRange.b;
                    Object obj2 = y3hVar.get(i5);
                    t9v t9vVar = obj2 instanceof t9v ? (t9v) obj2 : null;
                    p9x p9xVar = t9vVar != null ? new p9x(t9vVar.a, i5) : null;
                    ArrayList arrayListR1 = CollectionsKt.R0(new IntRange(intRange.b + (t9vVar == null ? 0 : 1), intRange.c, 1), i, i, true);
                    ArrayList arrayList3 = new ArrayList(jz4.q(i4, arrayListR1));
                    int i6 = 0;
                    for (Object obj3 : arrayListR1) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            iz4.p();
                            throw null;
                        }
                        List list2 = (List) obj3;
                        Integer num = (Integer) CollectionsKt.firstOrNull(list2);
                        x9v x9vVar = num != null ? (x9v) CollectionsKt.W(num.intValue(), y3hVar) : null;
                        w9v w9vVar = x9vVar instanceof w9v ? (w9v) x9vVar : null;
                        arrayList3.add(new q9x(w9vVar == null ? "GridRowPlaceholderKey_" + UUID.randomUUID() : "GridRowKey_" + w9vVar.a() + "_" + i6, i6, list2, i6 != arrayListR1.size() - 1));
                        i6 = i7;
                    }
                    collectionT0 = CollectionsKt.t0(collectionT0, new r9x(p9xVar, arrayList3));
                    i = 3;
                    i4 = 10;
                }
                return collectionT0;
            case 18:
                gbv gbvVar = (gbv) obj;
                pp00 pp00Var = gbvVar.g;
                gbvVar.h = pp00Var != null ? pp00Var.g() : 0L;
                return Unit.a;
            case 19:
                fr9 fr9Var = (fr9) obj;
                fr9Var.a.h(0.0f);
                fr9Var.b.h(-1);
                return Unit.a;
            case 20:
                vjv vjvVar = (vjv) obj;
                vjvVar.i.b(p2y.DeviceIntegrationChanged, a.c(i1y.ME));
                ln1.f0(a930.G(vjvVar), null, null, new tjv(vjvVar, objArr == true ? 1 : 0, b2), 3);
                vjvVar.G6();
                return Unit.a;
            case 21:
                return new w140(((guv) obj).a, j1f.c);
            case 22:
                el20 el20Var2 = ((SettingsFragment) obj).b;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 23:
                ewv ewvVar = (ewv) obj;
                uhl uhlVar = ewvVar.d;
                if (((bhw) ((nqw) uhlVar).getValue()).a == 9205357640488583168L || bhw.f(((bhw) ((nqw) uhlVar).getValue()).a)) {
                    return null;
                }
                return ewvVar.b.b(((bhw) ((nqw) uhlVar).getValue()).a);
            case 24:
                return Integer.valueOf(((k3w) obj).c);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Boolean.valueOf(((nqw) ((c7w) obj).b.l).getValue() != null);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                el20 el20Var3 = ((SmartDownloadActivity) obj).c;
                if (el20Var3 != null) {
                    return el20Var3;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                int i8 = SnackbarView.g;
                return Integer.valueOf(((SnackbarView) obj).getContext().getResources().getDimensionPixelOffset(R.dimen.default_drawable_padding));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                v2y v2yVar = ((quw) obj).a;
                return new j5n((auw) v2yVar.getValue(), (auw) v2yVar.getValue());
            default:
                return new ub2(((cvw) obj).d.a, Integer.MAX_VALUE, new LinkedHashMap());
        }
    }
}
