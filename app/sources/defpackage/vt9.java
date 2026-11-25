package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
import androidx.preference.DropDownPreference;
import com.alltrails.alltrails.ui.trail.recordings.TrailDetailsRecordingListFragment;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vt9 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vt9(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        ut9 ut9Var;
        p710 p710Var;
        v710 v710Var;
        ow0 ow0Var;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                DropDownPreference dropDownPreference = (DropDownPreference) obj;
                if (i >= 0) {
                    String string = dropDownPreference.V[i].toString();
                    if (string.equals(dropDownPreference.W)) {
                        return;
                    }
                    dropDownPreference.a(string);
                    dropDownPreference.setValue(string);
                    return;
                }
                return;
            case 1:
                if (i == -1 || (ut9Var = ((tmi) obj).d) == null) {
                    return;
                }
                ut9Var.setListSelectionHidden(false);
                return;
            case 2:
                ((SearchView) obj).o(i);
                return;
            default:
                TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = (TrailDetailsRecordingListFragment) obj;
                v710 v710Var2 = (v710) trailDetailsRecordingListFragment.C.get(i);
                x710 x710Var = trailDetailsRecordingListFragment.j;
                if (x710Var == null) {
                    Intrinsics.l("ugcStickySortTypeManager");
                    throw null;
                }
                v710Var2.getClass();
                Object obj2 = x710Var.a.get(y710.e);
                obj2.getClass();
                ((w710) obj2).a.g(v710Var2);
                lmz lmzVar = trailDetailsRecordingListFragment.l;
                if (lmzVar == null) {
                    Intrinsics.l("trailDetailsAnalyticsLogger");
                    throw null;
                }
                long jA0 = trailDetailsRecordingListFragment.a0();
                String str = v710Var2.b;
                int i2 = fzz.a[((ezz) trailDetailsRecordingListFragment.z.getValue()).ordinal()];
                if (i2 == 1) {
                    p710Var = p710.ActivitiesTab;
                } else {
                    if (i2 != 2) {
                        k530.a();
                        return;
                    }
                    p710Var = p710.ActivitiesSeeAll;
                }
                LinkedHashMap linkedHashMap = lmzVar.b;
                p710Var.getClass();
                switch (str) {
                    case "asc":
                        v710Var = u710.d;
                        break;
                    case "desc":
                        v710Var = t710.d;
                        break;
                    case "lowestRated":
                        v710Var = s710.d;
                        break;
                    case "highestRated":
                        v710Var = r710.d;
                        break;
                    default:
                        v710Var = q710.d;
                        break;
                }
                v710 v710Var3 = (v710) linkedHashMap.get(p710Var);
                if (v710Var3 != null) {
                    qw0 qw0VarC = lmz.c(v710Var3);
                    switch (kmz.d[p710Var.ordinal()]) {
                        case 1:
                            ow0Var = ow0.PhotosHero;
                            break;
                        case 2:
                            ow0Var = ow0.ReviewsTab;
                            break;
                        case 3:
                            ow0Var = ow0.ReviewsTabSeeAll;
                            break;
                        case 4:
                            ow0Var = ow0.PhotosTab;
                            break;
                        case 5:
                            ow0Var = ow0.PhotosTabSeeAll;
                            break;
                        case 6:
                            ow0Var = ow0.ActivitiesTab;
                            break;
                        case 7:
                            ow0Var = ow0.ActivitiesSeeAll;
                            break;
                        default:
                            k530.a();
                            return;
                    }
                    lmzVar.a.b(new c200(qw0VarC, ow0Var, lmz.c(v710Var), jA0));
                }
                linkedHashMap.put(p710Var, v710Var);
                return;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        byte b = this.b;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }

    private final void c(AdapterView adapterView) {
    }

    private final void d(AdapterView adapterView) {
    }
}
