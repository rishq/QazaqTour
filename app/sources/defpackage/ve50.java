package defpackage;

import android.content.Context;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ve50 extends o7 {
    public static final SparseArray h;
    public final Context c;
    public final gbl d;
    public final TelephonyManager e;
    public final te50 f;
    public ia40 g;

    static {
        SparseArray sparseArray = new SparseArray();
        h = sparseArray;
        sparseArray.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), u840.CONNECTED);
        int iOrdinal = NetworkInfo.DetailedState.AUTHENTICATING.ordinal();
        u840 u840Var = u840.CONNECTING;
        sparseArray.put(iOrdinal, u840Var);
        sparseArray.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), u840Var);
        sparseArray.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), u840Var);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), u840.DISCONNECTING);
        int iOrdinal2 = NetworkInfo.DetailedState.BLOCKED.ordinal();
        u840 u840Var2 = u840.DISCONNECTED;
        sparseArray.put(iOrdinal2, u840Var2);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), u840Var2);
        sparseArray.put(NetworkInfo.DetailedState.FAILED.ordinal(), u840Var2);
        sparseArray.put(NetworkInfo.DetailedState.IDLE.ordinal(), u840Var2);
        sparseArray.put(NetworkInfo.DetailedState.SCANNING.ordinal(), u840Var2);
        sparseArray.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), u840.SUSPENDED);
        sparseArray.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), u840Var);
        sparseArray.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), u840Var);
    }

    public ve50(Context context, gbl gblVar, te50 te50Var, ne20 ne20Var, mp60 mp60Var) {
        super(ne20Var, mp60Var);
        this.c = context;
        this.d = gblVar;
        this.f = te50Var;
        this.e = (TelephonyManager) context.getSystemService("phone");
    }
}
