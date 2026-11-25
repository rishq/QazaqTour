package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import com.alltrails.alltrails.ui.hiketogether.HikeTogetherEventActivity;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerActivity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailException;
import com.alltrails.alltrails.ui.referral.invite.ReferralInviteFragment;
import com.alltrails.alltrails.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.alltrails.inspiration.content.ui.InspirationalContentActivity;
import com.alltrails.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.text.StringsKt;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class us5 implements p61, cp9 {
    public final /* synthetic */ byte b;

    public us5(byte b) {
        this.b = b;
        switch (b) {
            case 22:
                ft10 ft10Var = ft10.a;
                break;
            default:
                if (Build.VERSION.SDK_INT >= 35) {
                }
                break;
        }
    }

    public static Intent a(Context context, bi6 bi6Var, String str, bpg bpgVar, boolean z, boolean z2) {
        context.getClass();
        bi6Var.getClass();
        str.getClass();
        bpgVar.getClass();
        Intent intent = new Intent(context, (Class<?>) InspirationalContentActivity.class);
        intent.putExtra("source_key_extra_id", bi6Var.name());
        intent.putExtra("slug_extra_id", str);
        intent.putExtra("location_extra_id", bpgVar.ordinal());
        intent.putExtra("auto_join_challenge", z);
        intent.putExtra("show_challenge_achievement_share", z2);
        return intent;
    }

    public static /* synthetic */ Intent b(Context context, bi6 bi6Var, String str, bpg bpgVar, boolean z, int i) {
        if ((i & 16) != 0) {
            z = false;
        }
        return a(context, bi6Var, str, bpgVar, z, false);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Multi-variable type inference failed */
    public static sxo c(ya00 ya00Var) {
        Double d;
        sqh sqhVar;
        sqh sqhVar2;
        Double d2;
        Object obj;
        ya00Var.getClass();
        Long l = ya00Var.a;
        String str = ya00Var.c;
        if (l == null || str == null) {
            return null;
        }
        long jLongValue = l.longValue();
        Long l2 = ya00Var.b;
        Double d3 = ya00Var.e;
        String str2 = ya00Var.f;
        Integer num = ya00Var.g;
        Double d4 = ya00Var.h;
        n3l n3lVar = d4 != null ? new n3l(d4.doubleValue()) : null;
        String str3 = ya00Var.d;
        String str4 = ya00Var.k;
        udr udrVar = ya00Var.l;
        String str5 = udrVar != null ? udrVar.c : null;
        ake akeVar = ya00Var.m;
        Double d5 = akeVar != null ? akeVar.a : null;
        Double d6 = akeVar != null ? akeVar.b : null;
        if (d5 == null || d6 == null) {
            d = null;
            sqhVar = null;
        } else {
            d = null;
            sqhVar = new sqh(d5.doubleValue(), d6.doubleValue());
        }
        ake akeVar2 = ya00Var.n;
        Double d7 = akeVar2 != null ? akeVar2.a : d;
        Double d8 = akeVar2 != null ? akeVar2.b : d;
        if (d7 == null || d8 == null) {
            Double d9 = d;
            sqhVar2 = d9;
            d2 = d9;
        } else {
            d2 = d;
            sqhVar2 = new sqh(d7.doubleValue(), d8.doubleValue());
        }
        Integer num2 = ya00Var.i;
        uua uuaVar = ya00Var.j;
        if (uuaVar != null) {
            String strB0 = CollectionsKt.b0(w52.v(new String[]{uuaVar.a, uuaVar.b}), ServerSentEventKt.SPACE, null, null, null, 62);
            boolean zT = StringsKt.T(strB0);
            obj = strB0;
            if (zT) {
                obj = d2;
            }
        } else {
            obj = d2;
        }
        q3h q3hVar = ya00Var.o;
        p3h p3hVarI = d2;
        if (q3hVar != null) {
            p3hVarI = iym.I(q3hVar);
        }
        return new sxo(jLongValue, str, l2, d3, str2, num, n3lVar, str3, str4, str5, sqhVar, sqhVar2, num2, obj, p3hVarI);
    }

    public static Intent d(Context context, tcs tcsVar, boolean z, String str, Long l, boolean z2, boolean z3, boolean z4, Boolean bool, String str2, String str3) throws RecordingDetailException {
        context.getClass();
        tcsVar.getClass();
        if (z && !(tcsVar instanceof mcs)) {
            throw new RecordingDetailException("fresh recordings require local ids");
        }
        Intent intent = new Intent(context, (Class<?>) RecordingDetailActivity.class);
        intent.putExtra("this is the identifier key", tcsVar);
        intent.putExtra("this is the fresh recording key", z);
        intent.putExtra("this is the new recording name key", str);
        intent.putExtra("this is the loaded trail id key", l);
        intent.putExtra("this is the should skip review flow key", z2);
        intent.putExtra("this is the show review edit key", z3);
        intent.putExtra("is_deep_link", z4);
        intent.putExtra("show_memory", bool);
        intent.putExtra("show_tagalong_accept_tag", str2);
        intent.putExtra("map_slug", str3);
        return intent;
    }

    public static Intent f(Context context, String str, ae0 ae0Var, int i) {
        int i2 = HikeTogetherEventActivity.t;
        boolean z = (i & 4) == 0;
        if ((i & 8) != 0) {
            ae0Var = null;
        }
        boolean z2 = (i & 16) == 0;
        context.getClass();
        str.getClass();
        Intent intentPutExtra = new Intent(context, (Class<?>) HikeTogetherEventActivity.class).putExtra("hike_together_event_id", str).putExtra("hike_together_event_created", z).putExtra("hike_together_entry_point", ae0Var != null ? ae0Var.name() : null).putExtra("hike_together_from_invite", z2);
        intentPutExtra.getClass();
        return intentPutExtra;
    }

    public static ArrayList g(ArrayList arrayList) {
        ArrayList<double[]> arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            cuq cuqVar = (cuq) obj;
            vei veiVarB = a.b();
            veiVarB.add(w52.w(cuqVar.a));
            if (i == arrayList.size() - 1) {
                veiVarB.add(w52.J(cuqVar.a));
            }
            oz4.w(arrayList2, a.a(veiVarB));
            i = i2;
        }
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        for (double[] dArr : arrayList2) {
            arrayList3.add(new vie(dArr[0], dArr[1], (n3l) null));
        }
        return arrayList3;
    }

    public static ReferralInviteFragment h() {
        return new ReferralInviteFragment();
    }

    public static PrivacyPreferenceChooserBottomSheetFragment i(PrivacyPreferenceChooserConfiguration privacyPreferenceChooserConfiguration) {
        PrivacyPreferenceChooserBottomSheetFragment privacyPreferenceChooserBottomSheetFragment = new PrivacyPreferenceChooserBottomSheetFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("privacy_preference_configuration", privacyPreferenceChooserConfiguration);
        privacyPreferenceChooserBottomSheetFragment.setArguments(bundle);
        return privacyPreferenceChooserBottomSheetFragment;
    }

    public static Intent j(Context context, a8e a8eVar, q8e q8eVar) {
        a8eVar.getClass();
        String string = UUID.randomUUID().toString();
        string.getClass();
        Intent intent = new Intent(context, (Class<?>) GalleryPagerActivity.class);
        a8eVar.a.put(string, q8eVar);
        intent.putExtra("GALLERY KEY", string);
        return intent;
    }

    public static void k() {
        File[] fileArrListFiles;
        if (bb20.Z()) {
            return;
        }
        File fileE = pjf.E();
        if (fileE == null) {
            fileArrListFiles = new File[0];
        } else {
            fileArrListFiles = fileE.listFiles(new b8a((byte) 2));
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            arrayList.add(wq60.K(file));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((jtg) obj).a()) {
                arrayList2.add(obj);
            }
        }
        List listB0 = CollectionsKt.B0(arrayList2, new p((byte) 6));
        JSONArray jSONArray = new JSONArray();
        Iterator it = ixr.l(0, Math.min(listB0.size(), 5)).iterator();
        while (((oug) it).d) {
            jSONArray.put(listB0.get(((hug) it).nextInt()));
        }
        pjf.U("crash_reports", jSONArray, new q(listB0, (byte) 1));
    }

    public static wbq n(boolean z, wbq wbqVar) {
        wbqVar.getClass();
        return wbq.c(wbqVar, null, z, 0L, null, false, 125);
    }

    public static wbq o(Set set, wbq wbqVar) {
        set.getClass();
        wbqVar.getClass();
        return wbq.c(wbqVar, set, false, 0L, null, false, 124);
    }

    public static wbq p(int i, wbq wbqVar) {
        wbqVar.getClass();
        return wbq.c(wbqVar, null, false, i, null, false, 123);
    }

    @Override // defpackage.p61
    public void t(Object obj) {
    }

    public String toString() {
        switch (this.b) {
            case 0:
                StringBuilder sbV = d6e.v("ConfigRenderOptions(", "json,showEnvVariableValues,");
                if (sbV.charAt(sbV.length() - 1) == ',') {
                    sbV.setLength(sbV.length() - 1);
                }
                sbV.append(")");
                return sbV.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.cp9
    public void l() {
    }

    public /* synthetic */ us5(byte b, boolean z) {
        this.b = b;
    }

    @Override // defpackage.cp9
    public void m(xc3 xc3Var, Bitmap bitmap) {
    }
}
