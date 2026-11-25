package defpackage;

import android.content.Context;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.connections.connectpage.ConnectionsFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n36 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vhi c;
    public final /* synthetic */ ConnectionsFragment d;

    public /* synthetic */ n36(vhi vhiVar, ConnectionsFragment connectionsFragment, byte b) {
        this.b = b;
        this.c = vhiVar;
        this.d = connectionsFragment;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x01e6  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RandomAccess randomAccessT0;
        t7f vmsVar;
        t7f c16Var;
        byte b = this.b;
        ConnectionsFragment connectionsFragment = this.d;
        vhi vhiVar = this.c;
        switch (b) {
            case 0:
                l8i l8iVar = (l8i) vhiVar.e;
                Context context = (Context) vhiVar.c;
                qyi qyiVar = (qyi) obj;
                vs5 vs5Var = ConnectionsFragment.r;
                qyiVar.getClass();
                String string = connectionsFragment.requireContext().getString(R.string.follower_requests);
                string.getClass();
                x36 x36Var = new x36(101L, string);
                f56 f56Var = connectionsFragment.g;
                if (f56Var == null) {
                    Intrinsics.l("connectionsParentNavigator");
                    throw null;
                }
                oy5 oy5Var = new oy5(0, f56Var, f56.class, "navigateToConnectionRequests", "navigateToConnectionRequests()V", 0, (byte) 10);
                if (qyiVar instanceof kyi) {
                    owm owmVarA = ((b06) vhiVar.i).a(x16.ConnectionRequestContactList);
                    n56 n56Var = (n56) ((kyi) qyiVar).a;
                    List list = n56Var.b;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list));
                    int i = 0;
                    for (Object obj2 : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            iz4.p();
                            throw null;
                        }
                        p26 p26VarM = c5q.M((d26) obj2, context);
                        ArrayList arrayList2 = arrayList;
                        arrayList2.add(new o26(p26VarM.e, p26VarM, new jv1(2, (w56) vhiVar.d, w56.class, "executeRequestConnectionUpdate", "executeRequestConnectionUpdate(Lcom/alltrails/alltrails/community/connections/model/ConnectionActionDetails;Lcom/alltrails/alltrails/util/analytics/AnalyticsEnumerations$CommunityConnectActionLocationValues;)V", 0, (byte) 11), (ft4) vhiVar.f, i, l8iVar, null, owmVarA, SyslogConstants.LOG_LOCAL4));
                        n56Var = n56Var;
                        arrayList = arrayList2;
                        i = i2;
                        vhiVar = vhiVar;
                    }
                    n56 n56Var2 = n56Var;
                    ArrayList arrayList3 = arrayList;
                    if (arrayList3.isEmpty()) {
                        randomAccessT0 = arrayList3;
                    } else {
                        int size = arrayList3.size();
                        int i3 = n56Var2.a;
                        if (size == i3) {
                            randomAccessT0 = arrayList3;
                        } else {
                            String string2 = context.getString(R.string.view_all_with_count, Integer.valueOf(i3));
                            string2.getClass();
                            randomAccessT0 = CollectionsKt.t0(arrayList3, new aj20(string2, oy5Var, l8iVar));
                        }
                    }
                } else {
                    randomAccessT0 = y9a.b;
                }
                return !((Collection) randomAccessT0).isEmpty() ? CollectionsKt.s0(a.c(x36Var), (Iterable) randomAccessT0) : randomAccessT0;
            default:
                Pair pair = (Pair) obj;
                vs5 vs5Var2 = ConnectionsFragment.r;
                pair.getClass();
                List<i16> list2 = ((b66) pair.b).a;
                ArrayList arrayList4 = new ArrayList();
                for (i16 i16Var : list2) {
                    int i4 = ((mls) ((lls) connectionsFragment.n.getValue()).c.U4()).c;
                    i16Var.getClass();
                    Boolean bool = i16Var instanceof h16 ? Boolean.TRUE : i16Var instanceof g16 ? null : Boolean.FALSE;
                    if (bool != null) {
                        a16 a16Var = i16Var.a;
                        boolean zBooleanValue = bool.booleanValue();
                        l8i l8iVar2 = (l8i) vhiVar.e;
                        Context context2 = (Context) vhiVar.c;
                        int i5 = w36.a[a16Var.ordinal()];
                        byte b2 = 1;
                        if (i5 != 1) {
                            byte b3 = 2;
                            if (i5 != 2) {
                                byte b4 = 3;
                                if (i5 != 3) {
                                    k530.a();
                                    return null;
                                }
                                vmsVar = new vms(new wms(a16Var.getId(), i4), new o36(vhiVar, b4), l8iVar2, (hz0) vhiVar.h);
                            } else {
                                String string3 = context2.getString(R.string.contacts);
                                string3.getClass();
                                long id = a16Var.getId();
                                String string4 = context2.getString(R.string.get_started);
                                string4.getClass();
                                c16Var = new c16(new d16(string3, string4, zBooleanValue, R.drawable.contacts_connect_icon, id), l8iVar2, new o36(vhiVar, b3));
                            }
                        } else {
                            String string5 = context2.getString(R.string.facebook);
                            string5.getClass();
                            long id2 = a16Var.getId();
                            String string6 = context2.getString(R.string.get_started);
                            string6.getClass();
                            c16Var = new c16(new d16(string5, string6, zBooleanValue, R.drawable.facebook_connect_icon, id2), l8iVar2, new o36(vhiVar, b2));
                        }
                        vmsVar = c16Var;
                    } else {
                        vmsVar = null;
                    }
                    if (vmsVar != null) {
                        arrayList4.add(vmsVar);
                    }
                }
                return arrayList4;
        }
    }
}
