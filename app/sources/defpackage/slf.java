package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class slf extends vj {
    public final /* synthetic */ byte a;
    public final Object b;

    public slf() {
        this.a = (byte) 1;
        this.b = al6.L(u8h.d, new m710((byte) 15));
    }

    @Override // defpackage.vj
    public final Intent a(Context context, Object obj) {
        switch (this.a) {
            case 0:
                Set set = (Set) obj;
                String str = (String) this.b;
                set.getClass();
                if (set.isEmpty()) {
                    k530.l("At least one permission is required!");
                    return null;
                }
                xo00 xo00VarO = zlv.o(new rz4(set, (byte) 0), zoa.z);
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                Iterator it = xo00VarO.a.iterator();
                while (it.hasNext()) {
                    arrayList.add(xo00VarO.b.invoke(it.next()));
                }
                wgj.B("HealthConnectClient", "Requesting " + set.size() + " permissions.");
                Intent intent = new Intent("androidx.health.ACTION_REQUEST_PERMISSIONS");
                intent.putParcelableArrayListExtra("requested_permissions_string", arrayList);
                if (str.length() <= 0) {
                    return intent;
                }
                intent.setPackage(str);
                return intent;
            default:
                Intent intent2 = (Intent) obj;
                intent2.getClass();
                return intent2;
        }
    }

    @Override // defpackage.vj
    public n030 b(Context context, Object obj) {
        switch (this.a) {
            case 0:
                ((Set) obj).getClass();
                return null;
            default:
                return super.b(context, obj);
        }
    }

    @Override // defpackage.vj
    public final Object c(Intent intent, int i) {
        Set setS;
        ArrayList parcelableArrayListExtra;
        switch (this.a) {
            case 0:
                if (intent == null || (parcelableArrayListExtra = intent.getParcelableArrayListExtra("granted_permissions_string")) == null || (setS = zlv.s(zlv.o(new rz4(parcelableArrayListExtra, (byte) 0), zoa.A))) == null) {
                    setS = jaa.b;
                }
                wgj.B("HealthConnectClient", "Granted " + setS.size() + " permissions.");
                return setS;
            default:
                if (intent != null) {
                    t9h t9hVar = (t9h) this.b;
                    Object objB = null;
                    try {
                        String stringExtra = intent.getStringExtra("upsell_result");
                        if (stringExtra != null) {
                            objB = t9hVar.b(cn3.V(qn10.Companion.serializer()), stringExtra);
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    qn10 qn10Var = (qn10) objB;
                    if (qn10Var != null) {
                        return qn10Var;
                    }
                }
                return mn10.INSTANCE;
        }
    }

    public slf(String str) {
        this.a = (byte) 0;
        this.b = str;
    }
}
