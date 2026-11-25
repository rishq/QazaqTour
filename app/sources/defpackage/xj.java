package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xj extends vj {
    public final /* synthetic */ byte a;

    public /* synthetic */ xj(byte b) {
        this.a = b;
    }

    public static n030 d(Context context, String[] strArr) {
        strArr.getClass();
        if (strArr.length == 0) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            return new n030(aaaVar);
        }
        for (String str : strArr) {
            if (szr.n(context, str) != 0) {
                return null;
            }
        }
        int iA = rjk.a(strArr.length);
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (String str2 : strArr) {
            linkedHashMap.put(str2, Boolean.TRUE);
        }
        return new n030(linkedHashMap);
    }

    public static Map e(Intent intent, int i) {
        if (i != -1) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            return aaaVar;
        }
        if (intent == null) {
            aaa aaaVar2 = aaa.b;
            aaaVar2.getClass();
            return aaaVar2;
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            aaa aaaVar3 = aaa.b;
            aaaVar3.getClass();
            return aaaVar3;
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i2 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i2 == 0));
        }
        return sjk.l(CollectionsKt.U0(w52.v(stringArrayExtra), arrayList));
    }

    @Override // defpackage.vj
    public final Intent a(Context context, Object obj) {
        Bundle bundleExtra;
        switch (this.a) {
            case 0:
                String[] strArr = (String[]) obj;
                strArr.getClass();
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
                intentPutExtra.getClass();
                return intentPutExtra;
            case 1:
                Intent intent = (Intent) obj;
                intent.getClass();
                return intent;
            case 2:
                IntentSenderRequest intentSenderRequestA = (IntentSenderRequest) obj;
                Intent intent2 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent c = intentSenderRequestA.getC();
                if (c != null && (bundleExtra = c.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    c.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (c.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        bq8 bq8Var = new bq8(intentSenderRequestA.getB());
                        bq8Var.l(null);
                        bq8Var.m(intentSenderRequestA.getE(), intentSenderRequestA.getD());
                        intentSenderRequestA = bq8Var.a();
                    }
                }
                intent2.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequestA);
                if (y.P(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent2);
                }
                return intent2;
            default:
                Set set = (Set) obj;
                set.getClass();
                Set set2 = set;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        if (!c.t((String) it.next(), "android.permission.health.", false)) {
                            k530.l("Unsupported health connect permission");
                            return null;
                        }
                    }
                }
                String[] strArr2 = (String[]) set.toArray(new String[0]);
                strArr2.getClass();
                Intent intentPutExtra2 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr2);
                intentPutExtra2.getClass();
                return intentPutExtra2;
        }
    }

    @Override // defpackage.vj
    public n030 b(Context context, Object obj) {
        switch (this.a) {
            case 0:
                return d(context, (String[]) obj);
            case 3:
                Set set = (Set) obj;
                set.getClass();
                n030 n030VarD = d(context, (String[]) set.toArray(new String[0]));
                if (n030VarD == null) {
                    return null;
                }
                Object objH = n030VarD.h();
                objH.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((Map) objH).entrySet()) {
                    Boolean bool = (Boolean) entry.getValue();
                    bool.getClass();
                    if (bool.booleanValue()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return new n030(linkedHashMap.keySet());
            default:
                return super.b(context, obj);
        }
    }

    @Override // defpackage.vj
    public final Object c(Intent intent, int i) {
        switch (this.a) {
            case 0:
                return e(intent, i);
            case 1:
                return new ActivityResult(intent, i);
            case 2:
                return new ActivityResult(intent, i);
            default:
                Map mapE = e(intent, i);
                mapE.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : mapE.entrySet()) {
                    Boolean bool = (Boolean) entry.getValue();
                    bool.getClass();
                    if (bool.booleanValue()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return linkedHashMap.keySet();
        }
    }
}
