package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lkj;", "Lvwl;", "Ljj;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@twl(ggz.ACTIVITY)
public class kj extends vwl {
    public final Context c;
    public final Activity d;

    public kj(Context context) {
        context.getClass();
        this.c = context;
        for (Object obj : vlv.e(context, new ij((byte) 0))) {
            if (((Context) obj) instanceof Activity) {
                this.d = (Activity) obj;
            }
        }
        obj = null;
        this.d = (Activity) obj;
    }

    @Override // defpackage.vwl
    public final enl a() {
        return new jj(this);
    }

    @Override // defpackage.vwl
    public final enl c(enl enlVar, Bundle bundle, nol nolVar) {
        Intent intent;
        int intExtra;
        String strEncode;
        jj jjVar = (jj) enlVar;
        Intent intentQ = jjVar.q();
        m050 m050Var = jjVar.c;
        if (intentQ == null) {
            throw new IllegalStateException(("Destination " + m050Var.f() + " does not have an Intent set.").toString());
        }
        Intent intent2 = new Intent(jjVar.q());
        if (bundle != null) {
            intent2.putExtras(bundle);
            String strP = jjVar.p();
            if (strP != null && strP.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(strP);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    strGroup.getClass();
                    if (!x9j.v(bundle, strGroup)) {
                        nxa.c("Could not find ", strGroup, " in ", bundle, " to fill data pattern ", strP);
                        return null;
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    mml mmlVar = (mml) jjVar.f().get(strGroup);
                    yol yolVarA = mmlVar != null ? mmlVar.a() : null;
                    if (yolVarA == null || (strEncode = yolVarA.h(yolVarA.a(bundle, strGroup))) == null) {
                        strEncode = Uri.encode(String.valueOf(bundle.get(strGroup)));
                    }
                    stringBuffer.append(strEncode);
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        Activity activity = this.d;
        if (activity == null) {
            intent2.addFlags(268435456);
        }
        if (nolVar != null && nolVar.i()) {
            intent2.addFlags(536870912);
        }
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", m050Var.f());
        Context context = this.c;
        Resources resources = context.getResources();
        if (nolVar != null) {
            int iC = nolVar.c();
            int iD = nolVar.d();
            if ((iC <= 0 || !Intrinsics.f(resources.getResourceTypeName(iC), "animator")) && (iD <= 0 || !Intrinsics.f(resources.getResourceTypeName(iD), "animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", iC);
                intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", iD).getClass();
            } else {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources.getResourceName(iC) + " and popExit resource " + resources.getResourceName(iD) + " when launching " + jjVar);
            }
        }
        context.startActivity(intent2);
        if (nolVar != null && activity != null) {
            int iA = nolVar.a();
            int iB = nolVar.b();
            if ((iA > 0 && Intrinsics.f(resources.getResourceTypeName(iA), "animator")) || (iB > 0 && Intrinsics.f(resources.getResourceTypeName(iB), "animator"))) {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring enter resource " + resources.getResourceName(iA) + " and exit resource " + resources.getResourceName(iB) + "when launching " + jjVar);
                return null;
            }
            if (iA >= 0 || iB >= 0) {
                if (iA < 0) {
                    iA = 0;
                }
                activity.overridePendingTransition(iA, iB >= 0 ? iB : 0);
            }
        }
        return null;
    }

    @Override // defpackage.vwl
    public final boolean j() {
        Activity activity = this.d;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
