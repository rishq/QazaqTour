package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bhs {
    public final s9 a;
    public final wvh b;
    public final Context c;
    public final ofy d;
    public final p9b e;
    public final PendingIntent f;
    public final NotificationManager g;
    public Notification h;
    public final g1s i;
    public final g1s j;

    public bhs(ugs ugsVar, w7i w7iVar, s9 s9Var, wvh wvhVar, Context context, yif yifVar, ofy ofyVar, zt9 zt9Var, hn hnVar, p9b p9bVar, ez6 ez6Var, kvf kvfVar, r110 r110Var, skd skdVar) {
        s9Var.getClass();
        wvhVar.getClass();
        yifVar.getClass();
        ofyVar.getClass();
        hnVar.getClass();
        r110Var.getClass();
        this.a = s9Var;
        this.b = wvhVar;
        this.c = context;
        this.d = ofyVar;
        this.e = p9bVar;
        ArrayList arrayList = new ArrayList();
        int i = HomepageActivity.O1;
        ezf ezfVar = ezf.Default;
        ezfVar.getClass();
        Intent intent = new Intent(context, (Class<?>) HomepageActivity.class);
        intent.putExtra("HomepageLauncherOriginKey", ezfVar.ordinal());
        arrayList.add(intent);
        Continuation continuation = null;
        arrayList.add(((in) hnVar).a(context, null, null));
        if (arrayList.isEmpty()) {
            k530.f("No intents added to TaskStackBuilder; cannot getPendingIntent");
            throw null;
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        this.f = PendingIntent.getActivities(context, 5774, intentArr, 201326592, null);
        Object systemService = context.getSystemService("notification");
        systemService.getClass();
        NotificationManager notificationManager = (NotificationManager) systemService;
        this.g = notificationManager;
        oh4 oh4VarA = ((zif) yifVar).a(lfe.b);
        g1s g1sVar = r110Var.o;
        ycd ycdVarA = ez6Var.a.a(ggc.TrexTurnByTurnLiveActivity);
        ozq ozqVar = (ozq) kvfVar.b;
        Boolean bool = Boolean.TRUE;
        ycd ycdVarV = j740.v(ut3.e0(oh4VarA, g1sVar, ycdVarA, ozqVar.b(qrm.b, bool), skdVar.a(), new ahs(null)));
        Boolean bool2 = Boolean.FALSE;
        c56 c56Var = i5w.a;
        this.i = oo3.U(ycdVarV, w7iVar, c56Var, bool2);
        this.j = oo3.U(new ycn(skdVar.a(), (byte) 26), w7iVar, c56Var, bool);
        String string = context.getString(R.string.recorder_notification_channel_name);
        string.getClass();
        NotificationChannel notificationChannel = new NotificationChannel("record_notification_channel_2", string, 3);
        notificationChannel.enableVibration(false);
        String string2 = context.getString(R.string.recorder_notification_channel_description);
        string2.getClass();
        notificationChannel.setDescription(string2);
        notificationManager.createNotificationChannel(notificationChannel);
        uq50.O(new ced(o41.t(new nfd(zt9Var.t(), new ycn(r110Var.k, (byte) 27), new vj5(3, continuation, (byte) 8)), 500L), new cbq((Object) this, continuation, (byte) 16), (byte) 2), w7iVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x003f  */
    public final lj a(dez dezVar) {
        hyi hyiVar;
        CharSequence charSequence;
        String string;
        t010 t010Var;
        hyi hyiVar2;
        boolean zBooleanValue = ((Boolean) this.i.b.getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) this.j.b.getValue()).booleanValue();
        p9b p9bVar = this.e;
        Context context = (Context) p9bVar.c;
        dezVar.getClass();
        r110 r110Var = (r110) p9bVar.d;
        f210 f210Var = ((g210) r110Var.k.b.getValue()).a;
        if (f210Var instanceof x110) {
            zBooleanValue = zBooleanValue2;
        }
        if (zBooleanValue) {
            d110 d110Var = (d110) r110Var.m.b.getValue();
            boolean z = d110Var.a && !d110Var.b;
            if (f210Var == null) {
                hyiVar2 = null;
            } else {
                if (f210Var instanceof c210) {
                    String string2 = context.getString(R.string.turn_by_turn_banner_proceed_to_route);
                    string2.getClass();
                    hyiVar = new hyi(string2, Integer.valueOf(R.drawable.ic_tbt_proceed_start), z, null, null);
                } else if (f210Var instanceof x110) {
                    String string3 = context.getString(((x110) f210Var).a);
                    string3.getClass();
                    hyiVar = new hyi(string3, null, z, null, null);
                } else if (f210Var instanceof z110) {
                    z110 z110Var = (z110) f210Var;
                    fez trail = dezVar.getTrail();
                    String trailName = trail != null ? trail.getTrailName() : null;
                    cpy cpyVarB = z110Var.b();
                    CharSequence charSequenceA = cpyVarB != null ? cpyVarB.a(context, null).a() : null;
                    cpy cpyVarC = z110Var.c();
                    CharSequence charSequenceA2 = cpyVarC != null ? cpyVarC.a(context, null).a() : null;
                    m17 m17VarD = z110Var.d();
                    i17 i17Var = m17VarD instanceof i17 ? (i17) m17VarD : null;
                    Integer numValueOf = (i17Var == null || (t010Var = i17Var.a) == null) ? null : Integer.valueOf(t010Var.notificationResId(o41.K(context)));
                    if (charSequenceA == null || StringsKt.T(charSequenceA)) {
                        if (charSequenceA2 == null) {
                            if (trailName == null) {
                                trailName = "";
                            }
                            charSequence = trailName;
                        } else {
                            charSequence = charSequenceA2;
                        }
                    } else if (charSequenceA2 == null || StringsKt.T(charSequenceA2)) {
                        charSequence = charSequenceA;
                    } else {
                        trailName = ((Object) charSequenceA2) + " · " + ((Object) charSequenceA);
                        charSequence = trailName;
                    }
                    hyiVar = new hyi(charSequence, numValueOf, z, numValueOf, (charSequenceA2 == null || (string = charSequenceA2.toString()) == null || StringsKt.T(string)) ? null : string);
                } else {
                    if (!(f210Var instanceof b210)) {
                        k530.a();
                        return null;
                    }
                    String string4 = context.getString(R.string.turn_by_turn_banner_recalculating);
                    string4.getClass();
                    hyiVar = new hyi(string4, null, z, null, null);
                }
                hyiVar2 = hyiVar;
            }
        } else {
            hyiVar2 = null;
        }
        Context context2 = this.c;
        d8n d8nVar = new d8n(context2, "record_notification_channel_2");
        d8nVar.h = this.f;
        d8nVar.k = 0;
        d8nVar.l(8, true);
        d8nVar.H = true;
        d8nVar.G.icon = R.drawable.qazaqtour_notification_icon;
        d8nVar.E = (byte) 1;
        ws10 ws10Var = this.a.a.k;
        ws10Var.getClass();
        lj jyiVar = dezVar.getStats() != null ? new jyi(context2, d8nVar, dezVar, ws10Var.u(), hyiVar2) : new f83(context2, d8nVar, dezVar);
        d8n d8nVarB = jyiVar.b();
        Bundle bundle = new Bundle();
        bundle.putInt("KEY_LAST_TRACK_RECORDER_STATUS", jyiVar.a().getTrackRecorderStatus().ordinal());
        d8nVarB.w = bundle;
        return jyiVar;
    }

    public final void b() {
        tfj.c(this.d.a(), "RecordingNotificationViewController", "cancel", null, 12);
        this.g.cancel(1);
    }

    public final void c(Intent intent) {
        if (intent == null || intent.getAction() == null || !"ACTION_CONTROL".equals(intent.getAction())) {
            return;
        }
        int intExtra = intent.getIntExtra("CONTROL_TYPE", -1);
        wvh wvhVar = this.b;
        if (intExtra == 1) {
            ((pcz) ((qdz) wvhVar.get())).E(b9m.RecordingNotification);
        } else {
            if (intExtra != 2) {
                return;
            }
            ((pcz) ((qdz) wvhVar.get())).w(b9m.RecordingNotification);
        }
    }

    public final void d(dez dezVar) {
        Bundle bundle;
        if (dezVar.getTrackRecorderStatus().isRecording()) {
            new s5d((byte) 2);
            gvp gvpVar = new gvp("RecordingNotificationViewController", "Computing notification values");
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
            lgjVar.f(gvpVar);
            sdz stats = dezVar.getStats();
            if (dezVar.getTrackRecorderStatus() == eez.OFF || dezVar.getB40.PRESENTATION_TYPE_MAP java.lang.String() == null || stats == null) {
                b();
                return;
            }
            lj ljVarA = a(dezVar);
            Notification notificationBuild = ljVarA.build();
            this.h = notificationBuild;
            eez eezVar = (notificationBuild == null || (bundle = notificationBuild.extras) == null) ? null : eez.values()[bundle.getInt("KEY_LAST_TRACK_RECORDER_STATUS", eez.values()[0].ordinal())];
            if ((ljVarA instanceof jyi) || eezVar != dezVar.getTrackRecorderStatus()) {
                this.g.notify(1, this.h);
            } else {
                tfj.b(this.d.a(), "RecordingNotificationViewController", "Not updating notification no change in status: " + eezVar, null, 12);
            }
            String str = StringsKt.T("") ? null : "";
            if (str != null) {
                ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
            }
            lgjVar.c(gvpVar);
        } else {
            b();
        }
        eez eezVar2 = eez.OFF;
    }
}
