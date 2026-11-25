package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.qazaqtour.qazaqtour.R;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jyi implements lj {
    public final Context a;
    public final d8n b;
    public final dez c;
    public final boolean d;
    public final hyi e;

    public jyi(Context context, d8n d8nVar, dez dezVar, boolean z, hyi hyiVar) {
        dezVar.getClass();
        this.a = context;
        this.b = d8nVar;
        this.c = dezVar;
        this.d = z;
        this.e = hyiVar;
    }

    @Override // defpackage.lj
    public final dez a() {
        return this.c;
    }

    @Override // defpackage.lj
    public final d8n b() {
        return this.b;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.lj
    public final Notification build() {
        String string;
        IconCompat iconCompat;
        d8n d8nVar = this.b;
        Notification notification = d8nVar.G;
        dez dezVar = this.c;
        sdz stats = dezVar.getStats();
        if (stats == null) {
            Notification notificationC = d8nVar.c();
            notificationC.getClass();
            return notificationC;
        }
        cc10 cc10Var = ggg.a;
        q3l q3lVar = q3l.a;
        boolean z = this.d;
        cc10 cc10Var2 = z ? q3lVar : cc10Var;
        a0a elapsedTimeInfo = dezVar.getElapsedTimeInfo();
        cc10 cc10Var3 = z ? q3lVar : cc10Var;
        Context context = this.a;
        Resources resources = context.getResources();
        resources.getClass();
        String strH = cc10Var3.h(resources);
        if (z) {
            cc10Var = q3lVar;
        }
        String strO = d6e.o(cc10Var.n(stats.getDistanceTotal(), bc10.DOUBLE_PLACE), ServerSentEventKt.SPACE, strH);
        Resources resources2 = context.getResources();
        resources2.getClass();
        String strG = cc10Var2.g(resources2, stats.getElevationGain(), bc10.WHOLE_NUMBER);
        if (elapsedTimeInfo.getSegmentStartMs() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - elapsedTimeInfo.a();
            d8nVar.m = true;
            d8nVar.l = true;
            notification.when = jCurrentTimeMillis;
        } else {
            String strD = ec10.d(elapsedTimeInfo.a() / 1000);
            d8nVar.l = false;
            d8nVar.o = d8n.e(strD);
        }
        String string2 = context.getString(R.string.navigator_stat_label_live_update_no_time, strO, strG);
        string2.getClass();
        d8nVar.j(string2);
        d8nVar.g = strO;
        int i = Build.VERSION.SDK_INT;
        if (i < 36) {
            Bundle bundle = d8nVar.w;
            if (bundle == null) {
                bundle = new Bundle();
                d8nVar.w = bundle;
            }
            bundle.putString("android.shortCriticalText", strO);
        }
        d8nVar.y = 1;
        d8nVar.l(2, dezVar.getTrackRecorderStatus().isActivelyRecording());
        Bundle bundle2 = d8nVar.w;
        if (bundle2 == null) {
            bundle2 = new Bundle();
            d8nVar.w = bundle2;
        }
        bundle2.putBoolean("android.requestPromotedOngoing", true);
        fez trail = dezVar.getTrail();
        hyi hyiVar = this.e;
        if (trail != null) {
            if (i >= 36) {
                Double userProgress = dezVar.getUserProgress();
                int iD = userProgress != null ? ixr.d(gmk.a(userProgress.doubleValue() * 100.0d), 0, 100) : 0;
                ggz activityType = dezVar.getActivityType();
                int iF0 = activityType != null ? fti.f0(activityType) : R.drawable.ic_denali_hiking;
                int iD2 = ixr.d(iD, 0, 100);
                o8n o8nVar = new o8n();
                o8nVar.a = new ArrayList();
                o8nVar.b = new ArrayList();
                o8nVar.c = 0;
                o8nVar.d = true;
                o8nVar.f = IconCompat.a(iF0, context);
                o8nVar.g = IconCompat.a(R.drawable.live_update_end_marker, context);
                n8n n8nVar = new n8n(iD2);
                n8nVar.b = context.getColor(R.color.color_segment_complete);
                n8n n8nVar2 = new n8n(100 - iD2);
                n8nVar2.b = context.getColor(R.color.color_segment_incomplete);
                List<n8n> listJ = iz4.j(n8nVar, n8nVar2);
                ArrayList arrayList = o8nVar.a;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    o8nVar.a = arrayList;
                }
                arrayList.clear();
                for (n8n n8nVar3 : listJ) {
                    ArrayList arrayList2 = o8nVar.a;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        o8nVar.a = arrayList2;
                    }
                    if (n8nVar3.a > 0) {
                        arrayList2.add(n8nVar3);
                    }
                }
                o8nVar.d = false;
                o8nVar.c = iD2;
                if (iD2 < 100) {
                    o8nVar.e = IconCompat.a(R.drawable.live_update_navigation_arrow, context);
                }
                d8nVar.x(o8nVar);
            }
            if (hyiVar == null) {
                d8nVar.e = d8n.e(iyi.L(trail.getTrailName()));
            } else {
                d8nVar.k(iyi.L(hyiVar.a.toString()));
                Integer num = hyiVar.b;
                IconCompat iconCompatB = null;
                Icon iconCreateWithResource = num != null ? Icon.createWithResource(context, num.intValue()) : null;
                if (iconCreateWithResource != null) {
                    PorterDuff.Mode mode = IconCompat.k;
                    int type = iconCreateWithResource.getType();
                    if (type != 2) {
                        if (type == 4) {
                            Uri uri = iconCreateWithResource.getUri();
                            uri.getClass();
                            String string3 = uri.toString();
                            string3.getClass();
                            iconCompat = new IconCompat(4);
                            iconCompat.b = string3;
                        } else if (type != 6) {
                            iconCompatB = new IconCompat(-1);
                            iconCompatB.b = iconCreateWithResource;
                        } else {
                            Uri uri2 = iconCreateWithResource.getUri();
                            uri2.getClass();
                            String string4 = uri2.toString();
                            string4.getClass();
                            iconCompat = new IconCompat(6);
                            iconCompat.b = string4;
                        }
                        iconCompatB = iconCompat;
                    } else {
                        iconCompatB = IconCompat.b(null, iconCreateWithResource.getResPackage(), iconCreateWithResource.getResId());
                    }
                }
                d8nVar.i = iconCompatB;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 36) {
                    Integer num2 = hyiVar.d;
                    if (num2 != null) {
                        notification.icon = num2.intValue();
                    }
                    String str = hyiVar.e;
                    if (str != null) {
                        d8nVar.g = str;
                        if (i2 < 36) {
                            Bundle bundle3 = d8nVar.w;
                            if (bundle3 == null) {
                                bundle3 = new Bundle();
                                d8nVar.w = bundle3;
                            }
                            bundle3.putString("android.shortCriticalText", str);
                        }
                    }
                }
            }
        } else {
            ggz activityType2 = dezVar.getActivityType();
            if (activityType2 == null || (string = activityType2.getName()) == null) {
                string = context.getString(R.string.hiking);
                string.getClass();
            }
            d8nVar.x(new c8n());
            d8nVar.k(iyi.L(string));
        }
        boolean z2 = hyiVar != null ? hyiVar.c : true;
        if (dezVar.getTrackRecorderStatus().isPaused()) {
            String string5 = context.getString(dezVar.getIsAutoPaused() ? R.string.turn_by_turn_banner_auto_pause : R.string.tracker_notification_control_state_paused);
            string5.getClass();
            d8nVar.k(iyi.L(string5));
        } else if (z2 && dezVar.getOffRoute()) {
            String string6 = context.getString(R.string.off_track_notification_title);
            string6.getClass();
            d8nVar.k(iyi.L(string6));
        }
        Notification notificationC2 = d8nVar.c();
        notificationC2.getClass();
        return notificationC2;
    }
}
