package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.alltrails.alltrails.ui.user.profile.ProfileActivity;
import com.alltrails.growth.plus.upsell.ui.modular.ProUpgradeActivity;
import io.ktor.server.http.content.PreCompressedKt;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.File;
import java.net.URL;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class exq implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ exq(byte b) {
        this.b = b;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0181  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        switch (this.b) {
            case 0:
                qtg qtgVar = (qtg) obj;
                qtgVar.getClass();
                return Boolean.valueOf(((zs5) qtgVar.a).j.c.isPowerSaveModeCaptureEnabled());
            case 1:
                return PreCompressedKt.respondStaticPath$lambda$13((Path) obj);
            case 2:
                return PreCompressedKt.respondStaticPath$lambda$14((Path) obj);
            case 3:
                return PreCompressedKt.respondStaticResource$lambda$15((URL) obj);
            case 4:
                return PreCompressedKt.respondStaticResource$lambda$16((URL) obj);
            case 5:
                return Boolean.valueOf(PreCompressedKt.respondStaticResource$lambda$17((URL) obj));
            case 6:
                return PreCompressedKt.respondStaticFile$lambda$11((File) obj);
            case 7:
                return PreCompressedKt.respondStaticFile$lambda$12((File) obj);
            case 8:
                return Unit.a;
            case 9:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 10:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 11:
                zi8 zi8Var = (zi8) obj;
                cj8 cj8VarC = jg3.c(zi8Var, "screen");
                List listJ = iz4.j("pro", "plus");
                listJ.getClass();
                zi8Var.c(cj8VarC, new hj8("PRO_PLUS_KEY", listJ));
                cj8 cj8Var = new cj8("screen");
                List listJ2 = iz4.j("pro", "plus");
                listJ2.getClass();
                zi8Var.c(cj8Var, new hj8("PRO_PLUS_KEY", listJ2), new cj8("download"));
                zi8Var.d(new cj8("pro"));
                return Unit.a;
            case 12:
                si8 si8Var = (si8) obj;
                si8Var.getClass();
                qj10 qj10Var = qj10.Hash;
                String key = qj10Var.getKey();
                String description = qj10Var.getDescription();
                oi8 oi8Var = oi8.a;
                si8Var.a(key, description, oi8Var);
                qj10 qj10Var2 = qj10.CampaignId;
                si8Var.a(qj10Var2.getKey(), qj10Var2.getDescription(), oi8Var);
                qj10 qj10Var3 = qj10.TierPreSelect;
                String key2 = qj10Var3.getKey();
                String description2 = qj10Var3.getDescription();
                wra entries = g3r.getEntries();
                ArrayList arrayList = new ArrayList(jz4.q(10, entries));
                Iterator<E> it = entries.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ii8) ((Enum) it.next())).getValue());
                }
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                si8Var.a(key2, description2, si8.b((String[]) Arrays.copyOf(strArr, strArr.length)));
                qj10 qj10Var4 = qj10.PeakOffer;
                si8Var.a(qj10Var4.getKey(), qj10Var4.getDescription(), oi8Var);
                qj10 qj10Var5 = qj10.PlusOffer;
                si8Var.a(qj10Var5.getKey(), qj10Var5.getDescription(), oi8Var);
                qj10 qj10Var6 = qj10.SheetProductId;
                si8Var.a(qj10Var6.getKey(), qj10Var6.getDescription(), oi8Var);
                qj10 qj10Var7 = qj10.FeatureName;
                String key3 = qj10Var7.getKey();
                String description3 = qj10Var7.getDescription();
                bge.Companion.getClass();
                ArrayList<bge> arrayList2 = see.c;
                arrayList2.getClass();
                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                for (bge bgeVar : arrayList2) {
                    see seeVar = see.a;
                    bgeVar.getClass();
                    arrayList3.add(bgeVar.getSerializedName());
                }
                si8Var.a(key3, description3, new pi8(arrayList3));
                return Unit.a;
            case 13:
                z8h z8hVar = (z8h) obj;
                car carVar = ProUpgradeActivity.i;
                z8hVar.getClass();
                z8hVar.l = true;
                return Unit.a;
            case 14:
                return iar.b;
            case 15:
                Context context = (Context) obj;
                List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent().setAction("android.intent.action.PROCESS_TEXT").setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE), 0);
                ArrayList arrayList4 = new ArrayList(listQueryIntentActivities.size());
                int size = listQueryIntentActivities.size();
                for (int i = 0; i < size; i++) {
                    ResolveInfo resolveInfo = listQueryIntentActivities.get(i);
                    ResolveInfo resolveInfo2 = resolveInfo;
                    if (context.getPackageName().equals(resolveInfo2.activityInfo.packageName)) {
                        arrayList4.add(resolveInfo);
                    } else {
                        ActivityInfo activityInfo = resolveInfo2.activityInfo;
                        if (activityInfo.exported && ((str = activityInfo.permission) == null || context.checkSelfPermission(str) == 0)) {
                            arrayList4.add(resolveInfo);
                        }
                    }
                }
                return arrayList4;
            case 16:
                ws10 ws10Var = (ws10) obj;
                int i2 = ProfileActivity.O;
                ws10Var.getClass();
                return Long.valueOf(ws10Var.p());
            case 17:
                zi8 zi8Var2 = (zi8) obj;
                zi8Var2.c(jg3.c(zi8Var2, "screen"), new cj8("profile"), new cj8("settings"), new cj8("connected-devices"));
                zi8Var2.d(new cj8("my"), new cj8("profile"), new cj8("settings"), new cj8("connected-devices"));
                return Unit.a;
            case 18:
                return Unit.a;
            case 19:
                nih nihVar = (nih) obj;
                nihVar.a = (short) 1332;
                nihVar.a(0, Float.valueOf(0.0f)).b = mgr.a;
                nihVar.a(666, Float.valueOf(290.0f));
                return Unit.a;
            case 20:
                nih nihVar2 = (nih) obj;
                nihVar2.a = (short) 1332;
                nihVar2.a(666, Float.valueOf(0.0f)).b = mgr.a;
                nihVar2.a(nihVar2.a, Float.valueOf(290.0f));
                return Unit.a;
            case 21:
                jiv.j((miv) obj, cfr.d);
                return Unit.a;
            case 22:
                ((miv) obj).getClass();
                return Unit.a;
            case 23:
                z8h z8hVar2 = (z8h) obj;
                z8hVar2.getClass();
                z8hVar2.c = true;
                return Unit.a;
            case 24:
                z8h z8hVar3 = (z8h) obj;
                z8hVar3.getClass();
                z8hVar3.c = true;
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                dvh dvhVar = (dvh) obj;
                rt60 rt60Var = dvhVar.b.c;
                long jO = rt60Var.o();
                rt60Var.k().q();
                try {
                    ((s0f) rt60Var.b).m(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, 1);
                    dvhVar.a();
                    return Unit.a;
                } finally {
                    u.D(rt60Var, jO);
                }
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                mfy mfyVar = (mfy) obj;
                mfyVar.getClass();
                mfyVar.c();
                mfyVar.d();
                mfyVar.f();
                mfyVar.a();
                mfyVar.e();
                return mfyVar;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((String) obj).getClass();
                return Unit.a;
            default:
                ((String) obj).getClass();
                return Unit.a;
        }
    }
}
