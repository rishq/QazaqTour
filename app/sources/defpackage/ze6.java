package defpackage;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ze6 implements g0l {
    public final /* synthetic */ af6 a;
    public final /* synthetic */ tu4 b;
    public final /* synthetic */ q c;
    public final /* synthetic */ re6 d;

    public ze6(af6 af6Var, tu4 tu4Var, q qVar, re6 re6Var) {
        this.a = af6Var;
        this.b = tu4Var;
        this.c = qVar;
        this.d = re6Var;
    }

    @Override // defpackage.g0l
    public final void b(Menu menu) {
        menu.getClass();
        this.b.invoke();
        lg6 lg6VarI6 = this.d.I6();
        menu.findItem(R.id.menu_edit_list_name_description);
        MenuItem menuItemFindItem = menu.findItem(R.id.menu_cancel_edit_list);
        af6 af6Var = this.a;
        af6Var.b = menuItemFindItem;
        af6Var.c = menu.findItem(R.id.menu_report_and_block);
        menu.findItem(R.id.menu_filter_sort);
        MenuItem menuItemFindItem2 = menu.findItem(R.id.menu_edit_list_contents_inline);
        if (menuItemFindItem2 == null) {
            menuItemFindItem2 = menu.findItem(R.id.menu_edit_lists);
        }
        af6Var.d = menuItemFindItem2;
        boolean z = lg6VarI6.e;
        if (menuItemFindItem2 != null) {
            menuItemFindItem2.setVisible(!z);
        }
        MenuItem menuItem = af6Var.b;
        if (menuItem != null) {
            menuItem.setVisible(z);
        }
        MenuItem menuItem2 = af6Var.c;
        if (menuItem2 != null) {
            syi.O(menuItem2, this.c);
        }
        if (af6Var.a instanceof fzi) {
            MenuItem menuItemFindItem3 = menu.findItem(R.id.menu_build_custom_route);
            if (menuItemFindItem3 != null) {
                menuItemFindItem3.setVisible(true);
            }
            MenuItem menuItemFindItem4 = menu.findItem(R.id.menu_upload_route);
            if (menuItemFindItem4 != null) {
                menuItemFindItem4.setVisible(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x017e  */
    @Override // defpackage.g0l
    public final boolean c(MenuItem menuItem) {
        Pair pair;
        Long lValueOf = 1001L;
        menuItem.getClass();
        int itemId = menuItem.getItemId();
        byte b = 2;
        re6 re6Var = this.d;
        if (itemId == 16908332) {
            hpr hprVar = re6Var.W;
            re6Var.j.getClass();
            hprVar.g(new v4o(b));
            return true;
        }
        byte b2 = 0;
        if (itemId == R.id.menu_cancel_edit_list) {
            re6Var.W6(false);
            return true;
        }
        if (itemId == R.id.menu_edit_lists || itemId == R.id.menu_edit_list_contents_inline) {
            re6Var.W6(true);
            return true;
        }
        byte b3 = 3;
        Continuation continuation = null;
        if (itemId == R.id.menu_share_list) {
            re6Var.getClass();
            ln1.f0(a930.G(re6Var), null, null, new qd6(re6Var, continuation, b3), 3);
            return true;
        }
        if (itemId == R.id.menu_edit_list_name_description) {
            re6Var.G6(fu6.None);
            return true;
        }
        byte b4 = 6;
        if (itemId == R.id.menu_upload_route) {
            re6Var.getClass();
            ln1.f0(a930.G(re6Var), null, null, new qd6(re6Var, continuation, b4), 3);
            return true;
        }
        if (itemId == R.id.menu_build_custom_route) {
            re6Var.getClass();
            ln1.f0(a930.G(re6Var), null, null, new qd6(re6Var, continuation, b2), 3);
            return true;
        }
        if (itemId != R.id.menu_copy_list) {
            if (itemId != R.id.menu_report_and_block) {
                if (itemId != R.id.menu_filter_sort) {
                    return false;
                }
                re6Var.O6();
                return true;
            }
            qzi qziVar = this.a.a;
            kzi kziVar = qziVar instanceof kzi ? (kzi) qziVar : null;
            if (kziVar != null) {
                long j = kziVar.d;
                qzi qziVar2 = re6Var.h;
                if (qziVar2 == null) {
                    lValueOf = null;
                } else if (qziVar2 instanceof kzi) {
                    lValueOf = Long.valueOf(((kzi) qziVar2).g);
                } else if (!(qziVar2 instanceof czi)) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    re6Var.c.b(new xh6(String.valueOf(lValueOf.longValue()), ar0.List, String.valueOf(j), cr0.ThirdPartyProfile));
                }
                c06.b(re6Var.q, j, null, 6);
                hpr hprVar2 = re6Var.W;
                re6Var.j.getClass();
                hprVar2.g(new v4o((byte) 8));
            }
            return true;
        }
        qzi qziVar3 = re6Var.h;
        if (qziVar3 != null) {
            if (qziVar3 instanceof kzi) {
                kzi kziVar2 = (kzi) qziVar3;
                pair = new Pair(Long.valueOf(kziVar2.g), Long.valueOf(kziVar2.d));
            } else if (qziVar3 instanceof czi) {
                pair = new Pair(lValueOf, Long.valueOf(((czi) qziVar3).d));
            }
            long jLongValue = ((Number) pair.b).longValue();
            long jLongValue2 = ((Number) pair.c).longValue();
            s9 s9Var = re6Var.E;
            s9Var.getClass();
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            if (ws10Var.r(jLongValue2)) {
                tfj tfjVarA = re6Var.K.a();
                StringBuilder sbP = fbu.p(jLongValue2, "Copy list should not be available for user ", " list ");
                sbP.append(jLongValue);
                tfj.h(tfjVarA, "ContentListFragmentViewModel", sbP.toString(), null, null, null, 28);
                return true;
            }
            if (!re6Var.f.isConnected()) {
                hpr hprVar3 = re6Var.W;
                re6Var.j.getClass();
                hprVar3.g(new v4o((byte) 10));
                return true;
            }
            jpi jpiVar = re6Var.i;
            jpiVar.getClass();
            vnh vnhVarD0 = ln1.D0(new vf3(new toi(jpiVar, jLongValue, (byte) 9), (byte) 2).E(re6Var.o).w(re6Var.p), "ContentListFragmentViewModel", null, null, new id6(re6Var, jLongValue2), 6);
            al5 al5Var = re6Var.V;
            al5Var.getClass();
            al5Var.a(vnhVarD0);
            return true;
        }
        i1f.i(qziVar3, "Attempting to share list with invalid LoadConfig ");
        return false;
    }

    @Override // defpackage.g0l
    public final void d(Menu menu, MenuInflater menuInflater) {
        Integer numValueOf;
        menu.getClass();
        menuInflater.getClass();
        qzi qziVar = this.a.a;
        if (qziVar.b) {
            boolean z = qziVar instanceof nzi;
            int i = R.menu.content_list_lists_menu;
            if (!z) {
                if (qziVar instanceof yyi) {
                    i = R.menu.content_list_activities_menu;
                } else if (qziVar instanceof czi) {
                    i = R.menu.content_list_completed_menu;
                } else if (qziVar instanceof hzi) {
                    i = R.menu.content_list_favorites_menu;
                } else if (qziVar instanceof pzi) {
                    i = R.menu.content_list_offline_maps_menu;
                } else if (qziVar instanceof fzi) {
                    i = R.menu.content_list_my_maps_menu;
                } else if (qziVar instanceof kzi) {
                    i = R.menu.content_list_custom_list_menu;
                }
            }
            numValueOf = Integer.valueOf(i);
        } else if (qziVar instanceof kzi) {
            numValueOf = Integer.valueOf(R.menu.content_list_custom_list_menu_third_party);
        } else {
            numValueOf = qziVar instanceof czi ? Integer.valueOf(R.menu.content_list_completed_menu_third_party) : null;
        }
        if (numValueOf != null) {
            menuInflater.inflate(numValueOf.intValue(), menu);
        }
    }
}
