package defpackage;

import android.app.DatePickerDialog;
import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.PrecomputedText;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.Window;
import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.mapbox.bindgen.Value;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class aij {
    public static final /* synthetic */ int a = 0;

    public static final int A(vzo vzoVar) {
        return (int) (vzoVar.e == lbo.Vertical ? vzoVar.f() & 4294967295L : vzoVar.f() >> 32);
    }

    public static float B(MotionEvent motionEvent, int i) {
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        if (i < motionEvent.getPointerCount()) {
            return motionEvent.getX(i) + rawX;
        }
        return 0.0f;
    }

    public static float C(MotionEvent motionEvent, int i) {
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        if (i < motionEvent.getPointerCount()) {
            return motionEvent.getY(i) + rawY;
        }
        return 0.0f;
    }

    public static final long D(long j) {
        vu9 vu9Var = wu9.c;
        long jH0 = bb20.H0(j, cv9.MILLISECONDS);
        int i = xty.b;
        return jH0;
    }

    public static String E(String str) {
        if (str == null || str.length() == 0) {
            lr6.k("Authorization response does not contain the signed_request");
            return null;
        }
        try {
            Object[] array = StringsKt__StringsKt.split$default(str, new String[]{"."}, false, 0, 6, null).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            if (strArr.length == 2) {
                byte[] bArrDecode = Base64.decode(strArr[1], 0);
                bArrDecode.getClass();
                String string = new JSONObject(new String(bArrDecode, Charsets.UTF_8)).getString("user_id");
                string.getClass();
                return string;
            }
            lr6.k("Failed to retrieve user_id from signed_request");
            return null;
        } catch (UnsupportedEncodingException | JSONException unused) {
        }
    }

    public static boolean F(CharSequence charSequence) {
        return (charSequence instanceof PrecomputedText) || (charSequence instanceof eyq);
    }

    public static final boolean G(long j, String str) {
        str.getClass();
        return StringsKt.L(str, "profile_photos/" + j + "/image", false);
    }

    public static final ve30 H(final j1s j1sVar) throws IOException {
        int iC = j1sVar.c();
        if (iC != 33639248) {
            throw new IOException("bad zip: expected " + z(33639248) + " but was " + z(iC));
        }
        j1sVar.skip(4L);
        short sF = j1sVar.f();
        int i = sF & 65535;
        if ((sF & 1) != 0) {
            k530.n("unsupported zip: general purpose bit flag=".concat(z(i)));
            return null;
        }
        int iF = j1sVar.f() & 65535;
        int iF2 = j1sVar.f() & 65535;
        int iF3 = j1sVar.f() & 65535;
        long jC = ((long) j1sVar.c()) & 4294967295L;
        final dls dlsVar = new dls();
        dlsVar.b = ((long) j1sVar.c()) & 4294967295L;
        final dls dlsVar2 = new dls();
        dlsVar2.b = ((long) j1sVar.c()) & 4294967295L;
        int iF4 = j1sVar.f() & 65535;
        int iF5 = j1sVar.f() & 65535;
        int iF6 = j1sVar.f() & 65535;
        j1sVar.skip(8L);
        final dls dlsVar3 = new dls();
        dlsVar3.b = ((long) j1sVar.c()) & 4294967295L;
        String strG = j1sVar.g(iF4);
        if (StringsKt.M(strG, (char) 0)) {
            k530.n("bad zip: filename contains 0x00");
            return null;
        }
        long j = dlsVar2.b == 4294967295L ? 8L : 0L;
        if (dlsVar.b == 4294967295L) {
            j += 8;
        }
        if (dlsVar3.b == 4294967295L) {
            j += 8;
        }
        final long j2 = j;
        final els elsVar = new els();
        final els elsVar2 = new els();
        final els elsVar3 = new els();
        final zks zksVar = new zks();
        I(j1sVar, iF5, new Function2() { // from class: ye30
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) throws IOException {
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                j1s j1sVar2 = j1sVar;
                if (iIntValue == 1) {
                    zks zksVar2 = zksVar;
                    if (zksVar2.b) {
                        k530.n("bad zip: zip64 extra repeated");
                        return null;
                    }
                    zksVar2.b = true;
                    if (jLongValue < j2) {
                        k530.n("bad zip: zip64 extra too short");
                        return null;
                    }
                    dls dlsVar4 = dlsVar2;
                    long jE = dlsVar4.b;
                    if (jE == 4294967295L) {
                        jE = j1sVar2.e();
                    }
                    dlsVar4.b = jE;
                    dls dlsVar5 = dlsVar;
                    dlsVar5.b = dlsVar5.b == 4294967295L ? j1sVar2.e() : 0L;
                    dls dlsVar6 = dlsVar3;
                    dlsVar6.b = dlsVar6.b == 4294967295L ? j1sVar2.e() : 0L;
                } else if (iIntValue == 10) {
                    if (jLongValue < 4) {
                        k530.n("bad zip: NTFS extra too short");
                        return null;
                    }
                    j1sVar2.skip(4L);
                    aij.I(j1sVar2, (int) (jLongValue - 4), new xe30(elsVar, j1sVar2, elsVar2, elsVar3));
                }
                return Unit.a;
            }
        });
        if (j2 > 0 && !zksVar.b) {
            k530.n("bad zip: zip64 extra required but absent");
            return null;
        }
        String strG2 = j1sVar.g(iF6);
        String str = oqp.c;
        return new ve30(pk5.E("/", false).d(strG), c.m(strG, "/", false), strG2, jC, dlsVar.b, dlsVar2.b, iF, dlsVar3.b, iF3, iF2, (Long) elsVar.b, (Long) elsVar2.b, (Long) elsVar3.b, 57344);
    }

    public static final void I(j1s j1sVar, int i, Function2 function2) throws IOException {
        fm3 fm3Var = j1sVar.c;
        long j = i;
        while (j != 0) {
            if (j < 4) {
                k530.n("bad zip: truncated header in extra field");
                return;
            }
            int iF = j1sVar.f() & 65535;
            long jF = ((long) j1sVar.f()) & 65535;
            long j2 = j - 4;
            if (j2 < jF) {
                k530.n("bad zip: truncated value in extra field");
                return;
            }
            j1sVar.n(jF);
            long j3 = fm3Var.c;
            function2.invoke(Integer.valueOf(iF), Long.valueOf(jF));
            long j4 = (fm3Var.c + jF) - j3;
            if (j4 < 0) {
                k530.n(fbu.f(iF, "unsupported zip: too many bytes processed for "));
                return;
            } else {
                if (j4 > 0) {
                    fm3Var.skip(j4);
                }
                j = j2 - jF;
            }
        }
    }

    public static final ve30 J(j1s j1sVar, ve30 ve30Var) throws IOException {
        int iC = j1sVar.c();
        if (iC != 67324752) {
            throw new IOException("bad zip: expected " + z(67324752) + " but was " + z(iC));
        }
        j1sVar.skip(2L);
        short sF = j1sVar.f();
        int i = sF & 65535;
        if ((sF & 1) != 0) {
            k530.n("unsupported zip: general purpose bit flag=".concat(z(i)));
            return null;
        }
        j1sVar.skip(18L);
        long jF = ((long) j1sVar.f()) & 65535;
        int iF = j1sVar.f() & 65535;
        j1sVar.skip(jF);
        if (ve30Var == null) {
            j1sVar.skip(iF);
            return null;
        }
        els elsVar = new els();
        els elsVar2 = new els();
        els elsVar3 = new els();
        I(j1sVar, iF, new xe30(j1sVar, elsVar, elsVar2, elsVar3));
        return new ve30(ve30Var.a, ve30Var.b, ve30Var.c, ve30Var.d, ve30Var.e, ve30Var.f, ve30Var.g, ve30Var.h, ve30Var.i, ve30Var.j, ve30Var.k, ve30Var.l, ve30Var.m, (Integer) elsVar.b, (Integer) elsVar2.b, (Integer) elsVar3.b);
    }

    public static final void K(Context context, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, float f, Function1 function1) {
        DatePickerDialog datePickerDialog = new DatePickerDialog(context, new as6(function1, (byte) 1), localDate.getYear(), localDate.getMonthValue() - 1, localDate.getDayOfMonth());
        datePickerDialog.getDatePicker().setMinDate(localDate2.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
        if (localDate3 != null) {
            datePickerDialog.getDatePicker().setMaxDate(localDate3.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
        }
        Window window = datePickerDialog.getWindow();
        if (window != null) {
            window.addFlags(2);
            window.setDimAmount(f);
        }
        datePickerDialog.show();
    }

    public static final String M(tev tevVar) {
        if (tevVar instanceof oev) {
            return null;
        }
        if (tevVar instanceof qev) {
            String strValueOf = String.valueOf(((qev) tevVar).b);
            strValueOf.getClass();
            return strValueOf;
        }
        if (tevVar instanceof sev) {
            String strValueOf2 = String.valueOf(((sev) tevVar).b);
            strValueOf2.getClass();
            return strValueOf2;
        }
        if (!(tevVar instanceof rev)) {
            k530.a();
            return null;
        }
        String strValueOf3 = String.valueOf(((rev) tevVar).b);
        strValueOf3.getClass();
        return strValueOf3;
    }

    public static final av0 N(tev tevVar) {
        if (tevVar != null) {
            if (tevVar instanceof oev) {
                return av0.Coordinate;
            }
            if (tevVar instanceof qev) {
                return av0.Poi;
            }
            if (tevVar instanceof sev) {
                return av0.Waypoint;
            }
            if (tevVar instanceof rev) {
                return av0.TrailPin;
            }
        }
        k530.a();
        return null;
    }

    public static final t60 O(xkz xkzVar) {
        xkzVar.getClass();
        if (xkzVar instanceof wkz) {
            return ((wkz) xkzVar).a();
        }
        if (xkzVar instanceof tkz) {
            return null;
        }
        k530.a();
        return null;
    }

    public static final eyg P(emv emvVar) {
        String strQ = c.q(emvVar.i(), CallerData.NA, "", false);
        if (Intrinsics.f(emvVar.b(), kmv.u)) {
            return emvVar.c() ? eyg.ENUM_NULLABLE : eyg.ENUM;
        }
        if (strQ.equals("kotlin.Int")) {
            return emvVar.c() ? eyg.INT_NULLABLE : eyg.INT;
        }
        if (strQ.equals("kotlin.Boolean")) {
            return emvVar.c() ? eyg.BOOL_NULLABLE : eyg.BOOL;
        }
        if (strQ.equals("kotlin.Double")) {
            return emvVar.c() ? eyg.DOUBLE_NULLABLE : eyg.DOUBLE;
        }
        if (strQ.equals("kotlin.Float")) {
            return emvVar.c() ? eyg.FLOAT_NULLABLE : eyg.FLOAT;
        }
        if (strQ.equals("kotlin.Long")) {
            return emvVar.c() ? eyg.LONG_NULLABLE : eyg.LONG;
        }
        if (strQ.equals("kotlin.String")) {
            return emvVar.c() ? eyg.STRING_NULLABLE : eyg.STRING;
        }
        if (strQ.equals("kotlin.IntArray")) {
            return eyg.INT_ARRAY;
        }
        if (strQ.equals("kotlin.DoubleArray")) {
            return eyg.DOUBLE_ARRAY;
        }
        if (strQ.equals("kotlin.BooleanArray")) {
            return eyg.BOOL_ARRAY;
        }
        if (strQ.equals("kotlin.FloatArray")) {
            return eyg.FLOAT_ARRAY;
        }
        if (strQ.equals("kotlin.LongArray")) {
            return eyg.LONG_ARRAY;
        }
        if (strQ.equals("kotlin.Array")) {
            return eyg.ARRAY;
        }
        return c.t(strQ, "kotlin.collections.ArrayList", false) ? eyg.LIST : eyg.UNKNOWN;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0263  */
    /* JADX WARN: Code duplicated, block: B:47:0x014c  */
    public static emt Q(fet fetVar, long j, boolean z, vkt vktVar, uz5 uz5Var, Context context, Map map, Map map2) {
        String str;
        String string;
        String string2;
        lr10 lr10Var;
        upt tptVar;
        String str2;
        String string3;
        String name;
        String strName;
        x8g x8gVar;
        boolean z2;
        String createdAt;
        fetVar.getClass();
        context.getClass();
        map.getClass();
        map2.getClass();
        long remoteId = fetVar.getRemoteId();
        long localId = fetVar.getLocalId();
        wq10 user = fetVar.getUser();
        long remoteId2 = user != null ? user.getRemoteId() : 0L;
        y30 y30Var = z30.Companion;
        wq10 user2 = fetVar.getUser();
        String uuid = user2 != null ? user2.getUuid() : null;
        y30Var.getClass();
        cot cotVar = new cot(remoteId, localId, remoteId2, y30.a(uuid), fetVar.getTrailId(), fetVar.getAssociatedRecordingRemoteId());
        wq10 user3 = fetVar.getUser();
        boolean z3 = user3 != null && j == user3.getRemoteId();
        String strH = mwr.H(fetVar.getUser());
        i2l metadata = fetVar.getMetadata();
        String strValueOf = (metadata == null || (createdAt = metadata.getCreatedAt()) == null) ? "" : String.valueOf(mri.Q(context, createdAt));
        List listC = a.c(fetVar.getActivity());
        List<ggz> obstacles = fetVar.getObstacles();
        obstacles.getClass();
        ArrayList<ggz> arrayListS0 = CollectionsKt.s0(listC, obstacles);
        ArrayList arrayList = new ArrayList(jz4.q(10, arrayListS0));
        for (ggz ggzVar : arrayListS0) {
            arrayList.add(ggzVar != null ? ggzVar.getName() : null);
        }
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str3 = (String) obj;
            if (str3 != null && !StringsKt.T(str3)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        for (String str4 : arrayList2) {
            str4.getClass();
            arrayList3.add(new h6y(str4, str4, false));
        }
        wq10 user4 = fetVar.getUser();
        if (user4 != null) {
            ri1.a.getClass();
            str = new oeg(ri1.a(context), d6e.j(user4.getRemoteId(), "v3/profile_photos/", "/image"), feg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        uh6 uh6Var = wh6.Companion;
        String strContentPrivacy = fetVar.contentPrivacy();
        uh6Var.getClass();
        if ((Intrinsics.f(strContentPrivacy, "private") ? wh6.PRIVATE : Intrinsics.f(strContentPrivacy, "public") ? wh6.PUBLIC : wh6.OTHER) != wh6.PUBLIC || fetVar.getAssociatedRecordingRemoteId() == 0) {
            string = "";
        } else {
            string = context.getString(R.string.user_track_view);
            string.getClass();
        }
        if (fetVar.getTrailName() == null || z) {
            string2 = "";
        } else {
            string2 = context.getString(R.string.review_view_trail, fetVar.getTrailName());
            string2.getClass();
        }
        String strE = obq.e(fetVar.getTrailId(), context);
        dot dotVarB = tht.b(fetVar);
        String str5 = dotVarB != null ? " - " + ((Object) mri.Q(context, dotVarB.e)) : null;
        if (uz5Var != null) {
            Object domain$default = s06.toDomain$default(uz5Var, null, 1, null);
            ect ectVar = gct.c;
            if (domain$default instanceof fct) {
                domain$default = null;
            }
            lr10Var = (lr10) domain$default;
        } else {
            lr10Var = null;
        }
        ert ertVar = new ert(lr10Var, false);
        Float fValueOf = fetVar.getRating() == 0 ? null : Float.valueOf(fetVar.getRating());
        Map map3 = vpt.a;
        if (fetVar.getTrailId() > 0 || fetVar.getAssociatedRecordingRemoteId() == 0) {
            long trailId = fetVar.getTrailId();
            String trailName = fetVar.getTrailName();
            trailName.getClass();
            tptVar = new tpt(trailId, trailName, strE);
        } else {
            long associatedRecordingRemoteId = fetVar.getAssociatedRecordingRemoteId();
            String associatedRecordingName = fetVar.getAssociatedRecordingName();
            if (StringsKt.T(associatedRecordingName)) {
                ggz activity = fetVar.getActivity();
                associatedRecordingName = activity != null ? activity.getName() : null;
                if (associatedRecordingName == null) {
                    associatedRecordingName = "";
                }
            }
            String str6 = associatedRecordingName;
            an.a aVar = an.Companion;
            ggz activity2 = fetVar.getActivity();
            an anVarValueById = aVar.valueById(activity2 != null ? activity2.getUid() : null);
            if (anVarValueById == null || (x8gVar = (x8g) vpt.a.get(anVarValueById)) == null) {
                mx8 mx8Var = mx8.a;
                x8gVar = fx8.j;
            }
            x8g x8gVar2 = x8gVar;
            if (z3) {
                z2 = true;
            } else {
                th6 th6Var = vh6.Companion;
                String strContentPrivacy2 = fetVar.contentPrivacy();
                th6Var.getClass();
                if (th6.a(strContentPrivacy2) == vh6.PUBLIC) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            tptVar = new spt(associatedRecordingRemoteId, str6, x8gVar2, z2);
        }
        if (str5 == null) {
            str5 = "";
        }
        boolean zIsFirstReview = fetVar.isFirstReview();
        List<iyr> ratingAttributes = fetVar.getRatingAttributes();
        ratingAttributes.getClass();
        ArrayList arrayList4 = new ArrayList();
        Iterator it = ratingAttributes.iterator();
        while (it.hasNext()) {
            String str7 = (String) map.get(((iyr) it.next()).a);
            Iterator it2 = it;
            p6y p6yVar = str7 != null ? new p6y(str7) : null;
            if (p6yVar != null) {
                arrayList4.add(p6yVar);
            }
            it = it2;
        }
        List<rnp> infoAttributes = fetVar.getInfoAttributes();
        infoAttributes.getClass();
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = infoAttributes.iterator();
        while (it3.hasNext()) {
            Iterator it4 = it3;
            String str8 = (String) map2.get(((rnp) it3.next()).a);
            if (str8 != null) {
                arrayList5.add(str8);
            }
            it3 = it4;
        }
        String strB0 = CollectionsKt.b0(arrayList5, ", ", null, null, null, 62);
        te9 te9Var = xe9.Companion;
        Integer numValueOf = Integer.valueOf(fetVar.getDifficulty());
        te9Var.getClass();
        xe9 xe9VarA = te9.a(numValueOf);
        if (xe9VarA == null || (strName = xe9VarA.name()) == null) {
            str2 = strB0;
            string3 = null;
        } else {
            Locale locale = Locale.ROOT;
            String lowerCase = strName.toLowerCase(locale);
            lowerCase.getClass();
            str2 = strB0;
            if (lowerCase.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf2 = String.valueOf(lowerCase.charAt(0));
                strValueOf2.getClass();
                String upperCase = strValueOf2.toUpperCase(locale);
                upperCase.getClass();
                sb.append((Object) upperCase);
                sb.append(lowerCase.substring(1));
                string3 = sb.toString();
            } else {
                string3 = lowerCase;
            }
        }
        List<ggz> obstacles2 = fetVar.getObstacles();
        obstacles2.getClass();
        String strB1 = CollectionsKt.b0(obstacles2, ", ", null, null, new ais((byte) 28), 30);
        ggz activity3 = fetVar.getActivity();
        return new emt(cotVar, z3, ertVar, strH, fValueOf, strValueOf, arrayList3, str, string, string2, tptVar, str5, zIsFirstReview, vktVar, arrayList4, str2, strB1, string3, (activity3 == null || (name = activity3.getName()) == null) ? "" : name);
    }

    public static final joq R(umq umqVar) {
        umqVar.getClass();
        long j = umqVar.a;
        vie vieVar = umqVar.b;
        String str = umqVar.c;
        lqq lqqVar = umqVar.d;
        boolean z = umqVar.e;
        return new joq(umqVar.f, j, vieVar, lqqVar, str, umqVar.g, z);
    }

    public static final Object S(ycd ycdVar, long j, to6 to6Var, yk6 yk6Var) throws Throwable {
        bgu bguVar = new bgu(ozg.b(yk6Var));
        udd uddVar = new udd(j, ycdVar, null);
        byte b = 1;
        uq50.O(new xdd(new gv6(uddVar, b), new e6m((Object) bguVar, (Continuation) null, (byte) 26), b), to6Var);
        Object objA = bguVar.a();
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0058  */
    /* JADX WARN: Code duplicated, block: B:19:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0074  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0074 -> B:21:0x0075). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object T(defpackage.t60 r8, java.util.Set r9, long r10, defpackage.yk6 r12) {
        /*
            boolean r0 = r12 instanceof defpackage.ui00
            if (r0 == 0) goto L13
            r0 = r12
            ui00 r0 = (defpackage.ui00) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            ui00 r0 = new ui00
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.m
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L3a
            long r8 = r0.l
            java.util.Collection r10 = r0.k
            java.util.Collection r10 = (java.util.Collection) r10
            t60 r11 = r0.j
            java.util.Iterator r2 = r0.i
            java.util.Collection r5 = r0.h
            java.util.Collection r5 = (java.util.Collection) r5
            defpackage.hzg.W(r12)
            r6 = r8
            r8 = r11
            r9 = r12
            r11 = r6
            goto L75
        L3a:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r4
        L40:
            defpackage.hzg.W(r12)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.HashSet r12 = new java.util.HashSet
            r12.<init>()
            java.util.Iterator r9 = r9.iterator()
            r6 = r10
            r10 = r12
            r11 = r6
            r2 = r9
        L52:
            boolean r9 = r2.hasNext()
            if (r9 == 0) goto L7c
            java.lang.Object r9 = r2.next()
            hi00 r9 = (defpackage.hi00) r9
            r5 = r10
            java.util.Collection r5 = (java.util.Collection) r5
            r0.h = r5
            r0.i = r2
            r0.j = r8
            r0.k = r5
            r0.l = r11
            r0.n = r3
            java.lang.Object r9 = r9.b(r11, r0)
            if (r9 != r1) goto L74
            return r1
        L74:
            r5 = r10
        L75:
            b80 r9 = (defpackage.b80) r9
            r10.add(r9)
            r10 = r5
            goto L52
        L7c:
            java.util.Set r10 = (java.util.Set) r10
            r9 = 4095(0xfff, float:5.738E-42)
            t60 r8 = defpackage.t60.a(r8, r4, r4, r10, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aij.T(t60, java.util.Set, long, yk6):java.lang.Object");
    }

    public static final void a(mek mekVar, Function0 function0, String str, uad uadVar, Function0 function1, Function0 function2, Function1 function3, o7l o7lVar, h5k h5kVar, luq luqVar, q9d q9dVar, Function1 function4, gh5 gh5Var, gh5 gh5Var2, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        q9d q9dVar2;
        Function1 function5;
        int i3;
        Function1 function6;
        q9d q9dVar3;
        int i4;
        pk5 pk5Var;
        char c;
        mekVar.getClass();
        function0.getClass();
        str.getClass();
        uadVar.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1179992737);
        if ((i & 48) == 0) {
            i2 = (wceVar2.h(mekVar) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (i & 32768) == 0 ? wceVar2.h(uadVar) : wceVar2.j(uadVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar2.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar2.j(function3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= (1073741824 & i) == 0 ? wceVar2.h(h5kVar) : wceVar2.j(h5kVar) ? 536870912 : 268435456;
        }
        int i5 = (wceVar2.j(luqVar) ? 4 : 2) | 28048;
        if (wceVar2.t0(i2 & 1, ((i2 & 306783377) == 306783376 && (i5 & 9363) == 9362) ? false : true)) {
            wceVar2.y0();
            int i6 = i & 1;
            pk5 pk5Var2 = qk5.a;
            if (i6 == 0 || wceVar2.R()) {
                q9d q9dVar4 = q9d.b;
                i3 = i5 & (-113);
                Object objO0 = wceVar2.o0();
                if (objO0 == pk5Var2) {
                    objO0 = new bek((byte) 8);
                    wceVar2.R0(objO0);
                }
                function6 = (Function1) objO0;
                q9dVar3 = q9dVar4;
            } else {
                wceVar2.w0();
                i3 = i5 & (-113);
                q9dVar3 = q9dVar;
                function6 = function4;
            }
            wceVar2.x();
            List list = igk.a;
            jhk jhkVar = uadVar.n;
            tfg tfgVarH = isg.H(cuh.TrailMarkersUnselected.getLayerSuffix(), cuh.TrailMarkersCluster.getLayerSuffix());
            boolean z = (i2 & 57344) == 16384 || ((i2 & 32768) != 0 && wceVar2.j(uadVar));
            Object objO1 = wceVar2.o0();
            if (z || objO1 == pk5Var2) {
                i4 = i3;
                pk5Var = pk5Var2;
                c = 0;
                aaj aajVar = new aaj(1, uadVar, uad.class, "onClusterClick", "onClusterClick(Ljava/util/List;)V", 0, (byte) 29);
                wceVar2.R0(aajVar);
                objO1 = aajVar;
            } else {
                i4 = i3;
                pk5Var = pk5Var2;
                c = 0;
            }
            Function1 function7 = (Function1) ((dfh) objO1);
            boolean z2 = (3670016 & i2) == c;
            Object objO2 = wceVar2.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new zw(function2, (byte) 24);
                wceVar2.R0(objO2);
            }
            wceVar = wceVar2;
            ftj.a.a(o7lVar, mekVar, jhkVar, str, function1, h5kVar, tfgVarH, function3, function7, null, gh5Var, gh5Var2, null, null, null, (Function2) objO2, null, null, null, null, luqVar, q9dVar3, function6, wceVar, ((i2 >> 24) & 14) | (i2 & SyslogConstants.LOG_ALERT) | 512 | (i2 & 7168) | ((i2 >> 3) & 57344) | ((i2 >> 12) & 458752) | (29360128 & i2), 54, i4 & 1022, 1012224);
            q9dVar2 = q9dVar3;
            function5 = function6;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            q9dVar2 = q9dVar;
            function5 = function4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kgk(mekVar, function0, str, uadVar, function1, function2, function3, o7lVar, h5kVar, luqVar, q9dVar2, function5, gh5Var, gh5Var2, i);
        }
    }

    public static final void b(o7 o7Var, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        boolean z;
        o7Var.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(902231468);
        int i2 = i | (wceVar.j(o7Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            ka3 ka3Var = jy9.g;
            fk3 fk3Var = fk3.a;
            o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
            ia3 ia3Var = jy9.p;
            g42 g42Var = al6.d;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarA);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            boolean z2 = false;
            baj.l(wceVar, 0);
            zfx.b.getClass();
            e78.d(wceVar, phw.g(l7lVar, y29.H));
            i1r i1rVarH = o7Var.h();
            if (i1rVarH == null) {
                wceVar.F0(-1771372805);
                wceVar.w(false);
            } else {
                wceVar.F0(-1771372804);
                i1r.Companion.getClass();
                h1r.a(i1rVarH).e(k1r.Medium, wceVar, 6);
                e78.d(wceVar, phw.g(l7lVar, y29.C));
                Unit unit = Unit.a;
                z2 = false;
                wceVar.w(false);
            }
            vlf vlfVar = vlf.u;
            bpy bpyVar = (bpy) o7Var.a;
            riy riyVar = riy.Size400;
            l29 l29Var = l29.d;
            vlfVar.y(bpyVar, null, new uhy(3), l29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            float f = y29.E;
            e78.d(wceVar, phw.g(l7lVar, f));
            vlfVar.I((bpy) o7Var.b, ut3.H0(l7lVar, y29.D, 0.0f, 2), new uhy(3), l29Var, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 992);
            jwo.t(l7lVar, y29.G, wceVar, true);
            o7l o7lVarA2 = fk3Var.a(l7lVar, jy9.j);
            x05 x05VarA2 = v05.a(g42Var, jy9.o, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarA2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            zfj.e(o7Var.i(), function0, phw.e(l7lVar, 1.0f), wceVar, (i2 & SyslogConstants.LOG_ALERT) | 384);
            o7v o7vVarM = o7Var.m();
            if (o7vVarM == null) {
                wceVar.F0(-1685397827);
                wceVar.w(false);
                z = true;
            } else {
                jwo.q(wceVar, -1685397826, l7lVar, f, wceVar);
                jy9 jy9Var = jy9.r;
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                bpy bpyVar2 = o7vVarM.a;
                int i3 = (i2 & 896) | 3120;
                z = true;
                jy9Var.B(bpyVar2, null, function1, o7lVarE, null, false, false, null, 0, 0, wceVar, i3, 4080);
                Unit unit2 = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(z);
            wceVar.w(z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi((Object) o7Var, (Object) function0, (Object) function1, i, (byte) 26);
        }
    }

    public static final void c(tfg tfgVar, String str, njp njpVar, rk5 rk5Var, int i) {
        boolean z;
        njp njpVar2;
        tfgVar.getClass();
        List list = tfgVar.b;
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-592995213);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.h(str) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (((ijp) it.next()).e()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(kf60.S((ijp) it2.next()));
            }
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
            }
            String str2 = (String) objO0;
            boolean zH = wceVar.h(null);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new xje(str2);
                Unit unit = Unit.a;
                wceVar.R0(objO1);
            }
            xje xjeVar = (xje) objO1;
            xjeVar.j(new lje(new hfj(arrayList)));
            uex uexVarR = wgj.R(njpVar.a(), njpVar.b(), null, null, null, null, wceVar, 0, 124);
            boolean zH2 = wceVar.h(uexVarR);
            Object objO2 = wceVar.o0();
            if (zH2 || objO2 == pk5Var) {
                njpVar2 = njpVar;
                objO2 = new jjp(njpVar2, uexVarR, null);
                wceVar.R0(objO2);
            } else {
                njpVar2 = njpVar;
            }
            f6j.b(uexVarR, (y3e) objO2, wceVar, 0);
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            Object objD = d6e.d(830656548, -492369756, wceVar);
            if (objD == pk5Var) {
                objD = new cyx();
                wceVar.R0(objD);
            }
            wceVar.w(false);
            cyx cyxVar = (cyx) objD;
            y4c y4cVar = new y4c("case");
            y4c y4cVar2 = new y4c("==");
            y4cVar2.e(p9d.Selected.getKey());
            y4cVar2.j(true);
            Unit unit2 = Unit.a;
            y4cVar.b.add(y4cVar2.c());
            y4cVar.h("");
            y4cVar.h(uexVarR.a);
            ((nqw) cyxVar.e).setValue(new peg(y4cVar.c(), null));
            cyxVar.b(t7g.d);
            cyxVar.c(yhy.g);
            njp.a.getClass();
            ((nqw) cyxVar.E0).setValue(new s05(kjp.c));
            ((nqw) cyxVar.H0).setValue(new rl9(2.0d));
            ((nqw) cyxVar.P).setValue(new rl9(13.0d));
            ((nqw) cyxVar.A).setValue(new cdx(a.c("QazaqTour Aeonik Medium")));
            ((nqw) cyxVar.I).setValue(new ml9(kjp.b));
            ((nqw) cyxVar.J).setValue(new lg3(true));
            ((nqw) cyxVar.t).setValue(new rl9((Value) yg8.C(p9d.Priority.getKey())));
            ((nqw) cyxVar.d).setValue(new lg3(false));
            ((nqw) cyxVar.B).setValue(new lg3(false));
            e9j.z(xjeVar, str, cyxVar, wceVar, i3 | 8);
            wceVar.w(false);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO3);
            }
            uhl uhlVar = (uhl) objO3;
            Boolean boolValueOf = Boolean.valueOf(z);
            Boolean bool = (Boolean) uhlVar.getValue();
            bool.getClass();
            boolean zI = (i3 == 32) | wceVar.i(z);
            Object objO4 = wceVar.o0();
            if (zI || objO4 == pk5Var) {
                jz jzVar = new jz(uhlVar, str, z, njpVar2, null);
                wceVar.R0(jzVar);
                objO4 = jzVar;
            }
            f6j.a(boolValueOf, bool, str, (y3e) objO4, wceVar, (i2 << 3) & 896);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) tfgVar, (Object) str, (Object) njpVar, i, (byte) 24);
        }
    }

    public static final void d(o4q o4qVar, Function0 function0, boolean z, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        Function0 function2;
        o7l o7lVar2;
        wa1 wa1Var;
        Function0 function3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1839227514);
        int i2 = i | (wceVar.h(o4qVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            ja3 ja3Var = jy9.m;
            o7lVar2 = l7l.b;
            o7l o7lVarC = function0 != null ? androidx.compose.foundation.b.c(o7lVar2, false, null, null, function0, 15) : o7lVar2;
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var2 = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var2);
            wa1 wa1Var3 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var4 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var4);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var5 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var5);
            String str = o4qVar.c;
            String str2 = o4qVar.b;
            qw2 qw2Var = qw2.Large;
            if (function0 == null) {
                wceVar.F0(576643742);
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new ryp((byte) 5);
                    wceVar.R0(objO0);
                }
                wceVar.w(false);
                function3 = (Function0) objO0;
                wa1Var = wa1Var5;
            } else {
                wceVar.F0(1126979758);
                wceVar.w(false);
                wa1Var = wa1Var5;
                function3 = function0;
            }
            qw2 qw2Var2 = qw2.Medium;
            qw2Var2.getClass();
            o7l o7lVarN = phw.n(o7lVar2, qw2Var2.m634getImageSizeD9Ej5fM());
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(o7lVarN, owtVar);
            mx8 mx8Var = zfx.a;
            wa1 wa1Var6 = wa1Var;
            cm60.b(new sw2(str), str2, qw2Var, uq50.m(yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), qw2Var2.m633getBorderStrokeD9Ej5fM(), py8.d.d(wceVar), owtVar), function3, false, wceVar, 384, 32);
            e78.d(wceVar, phw.n(o7lVar2, y29.E));
            jy9 jy9Var = al6.f;
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(jy9Var, jy9.o, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var2);
            h7z.f(wceVar, q2qVarP2, wa1Var3);
            u.A(iHashCode2, wceVar, wa1Var4, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var6);
            vlf vlfVar = vlf.u;
            String str3 = o4qVar.b;
            vlfVar.I(yjx.g(str3, str3), null, null, n29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
            vlfVar.I(new bpy(R.string.tagalong_drawer_pet), null, null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
            wceVar = wceVar;
            wceVar.w(true);
            if (z) {
                function2 = function1;
                thj.i(yjx.h(577295300, R.string.tagalong_drawer_cta_remove, wceVar), function2, null, wceVar, (i2 >> 6) & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            } else {
                function2 = function1;
                wceVar.F0(577414464);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            function2 = function1;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk(o4qVar, function0, z, function2, o7lVar2, i);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void e(final float f, Function1 function1, Function1 function2, Function0 function0, String str, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        fqw fqwVar;
        Object a0vVar;
        fqw fqwVar2;
        final float f2;
        hb1 hb1Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-714228321);
        if ((i & 6) == 0) {
            i2 = (wceVar.e(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(str) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            mx8 mx8Var = zfx.a;
            final long jD = ry8.d.d(wceVar);
            final long jD2 = my8.d.d(wceVar);
            float fG0 = ln1.G0(5.0f, wceVar);
            final float fG1 = ln1.G0(2.5f, wceVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.a(0.0f);
                wceVar.R0(objO0);
            }
            fqw fqwVar3 = (fqw) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.a(0.0f);
                wceVar.R0(objO1);
            }
            fqw fqwVar4 = (fqw) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = isg.y(h.b, wceVar);
                wceVar.R0(objO2);
            }
            to6 to6Var = (to6) objO2;
            final long jD3 = py8.d.d(wceVar);
            final float fG2 = ln1.G0(8.0f, wceVar);
            final float fG3 = ln1.G0(6.0f, wceVar);
            String strD0 = uq50.d0(wceVar, R.string.accessibility_scrub_bar_click_label);
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO3 = wceVar.o0();
            if (z || objO3 == pk5Var) {
                objO3 = new xzu(function1, fqwVar3, (byte) 0);
                wceVar.R0(objO3);
            }
            qr9 qr9VarB = or9.b(wceVar, (Function1) objO3);
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = u.d(wceVar);
            }
            lgl lglVar = (lgl) objO4;
            Object objO5 = wceVar.o0();
            if (objO5 == pk5Var) {
                objO5 = cn3.a(0.0f);
                wceVar.R0(objO5);
            }
            hb1 hb1Var2 = (hb1) objO5;
            Float fValueOf = Float.valueOf(f);
            boolean zE = wceVar.e(fG0) | ((i2 & 896) == 256) | wceVar.j(to6Var) | wceVar.j(hb1Var2);
            Object objO6 = wceVar.o0();
            if (zE || objO6 == pk5Var) {
                fqwVar = fqwVar4;
                fqwVar2 = fqwVar3;
                f2 = fG0;
                a0vVar = new a0v(f2, function2, to6Var, fqwVar, fqwVar2, hb1Var2);
                hb1Var = hb1Var2;
                wceVar.R0(a0vVar);
            } else {
                hb1Var = hb1Var2;
                fqwVar = fqwVar4;
                fqwVar2 = fqwVar3;
                a0vVar = objO6;
                f2 = fG0;
            }
            o7l o7lVarA = owx.a(o7lVar, fValueOf, (PointerInputEventHandler) a0vVar);
            lbo lboVar = lbo.Horizontal;
            boolean zJ = wceVar.j(hb1Var);
            Object objO7 = wceVar.o0();
            Continuation continuation = null;
            if (zJ || objO7 == pk5Var) {
                objO7 = new b0v(hb1Var, continuation, (byte) 0);
                wceVar.R0(objO7);
            }
            y3e y3eVar = (y3e) objO7;
            boolean zJ2 = wceVar.j(hb1Var);
            Object objO8 = wceVar.o0();
            if (zJ2 || objO8 == pk5Var) {
                objO8 = new b0v(hb1Var, continuation, (byte) 1);
                wceVar.R0(objO8);
            }
            o7l o7lVarA2 = or9.a(o7lVarA, qr9VarB, lboVar, false, lglVar, false, y3eVar, (y3e) objO8, false, 148);
            zfx.b.getClass();
            o7l o7lVarE = phw.e(ut3.H0(o7lVarA2, y29.C, 0.0f, 2), 1.0f);
            boolean zH = wceVar.h(r28) | ((57344 & i2) == 16384) | ((i2 & 7168) == 2048);
            Object objO9 = wceVar.o0();
            if (zH || objO9 == pk5Var) {
                objO9 = new qks(str, strD0, function0, (byte) 11);
                wceVar.R0(objO9);
            }
            o7l o7lVarC = yhv.c(o7lVarE, false, (Function1) objO9);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            int i3 = i2;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            o7l o7lVarE2 = phw.e(l7l.b, 1.0f);
            boolean zE2 = ((i3 & 14) == 4) | wceVar.e(r29) | wceVar.g(jD) | wceVar.e(f2) | wceVar.g(r26) | wceVar.j(hb1Var) | wceVar.e(fG2) | wceVar.g(jD3) | wceVar.e(fG3);
            Object objO10 = wceVar.o0();
            if (zE2 || objO10 == pk5Var) {
                final fqw fqwVar5 = fqwVar;
                final fqw fqwVar6 = fqwVar2;
                final hb1 hb1Var3 = hb1Var;
                Function1 function3 = new Function1() { // from class: yzu
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        char c;
                        long j;
                        float f3;
                        yr9 yr9Var = (yr9) obj;
                        yr9Var.getClass();
                        long jE = yr9Var.e();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (jE >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jE & 4294967295L));
                        fqwVar6.h(fIntBitsToFloat);
                        float f4 = f * fIntBitsToFloat;
                        float f5 = fG1;
                        float fC = ixr.c(f4 - f5, 0.0f, fIntBitsToFloat);
                        fqw fqwVar7 = fqwVar5;
                        fqwVar7.h(fC);
                        float f6 = fIntBitsToFloat2 / 2.0f;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat - f5)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
                        long j2 = jD;
                        float f7 = f2;
                        yr9.O0(yr9Var, j2, jFloatToRawIntBits, jFloatToRawIntBits2, f7, 1, null, 480);
                        float fG = fqwVar7.g();
                        long j3 = jD2;
                        if (fG > 0.0f) {
                            yr9.O0(yr9Var, j3, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), (((long) Float.floatToRawIntBits(fqwVar7.g())) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), f7, 1, null, 480);
                        }
                        float fG4 = f5 + fqwVar7.g();
                        hb1 hb1Var4 = hb1Var3;
                        float fFloatValue = ((Number) hb1Var4.e()).floatValue();
                        float f8 = fG2;
                        if (fFloatValue > 0.0f) {
                            c = ' ';
                            j = 4294967295L;
                            f3 = f8;
                            yr9.J0(yr9Var, vz4.c(j3, 0.15f), ((Number) hb1Var4.e()).floatValue() * 1.5f * f8, (((long) Float.floatToRawIntBits(fG4)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), 0.0f, null, SyslogConstants.LOG_CLOCK);
                        } else {
                            c = ' ';
                            j = 4294967295L;
                            f3 = f8;
                        }
                        yr9.J0(yr9Var, jD3, f3, (((long) Float.floatToRawIntBits(fG4)) << c) | (((long) Float.floatToRawIntBits(f6)) & j), 0.0f, null, SyslogConstants.LOG_CLOCK);
                        long jFloatToRawIntBits3 = Float.floatToRawIntBits(fG4);
                        yr9.J0(yr9Var, j3, fG3, (((long) Float.floatToRawIntBits(f6)) & j) | (jFloatToRawIntBits3 << c), 0.0f, null, SyslogConstants.LOG_CLOCK);
                        return Unit.a;
                    }
                };
                wceVar.R0(function3);
                objO10 = function3;
            }
            o41.a(6, wceVar, o7lVarE2, (Function1) objO10);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new efp(f, function1, function2, function0, str, o7lVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object f(hb1 hb1Var, yk6 yk6Var) {
        c0v c0vVar;
        if (yk6Var instanceof c0v) {
            c0vVar = (c0v) yk6Var;
            int i = c0vVar.i;
            if ((i & Level.ALL_INT) != 0) {
                c0vVar.i = i - Level.ALL_INT;
            } else {
                c0vVar = new c0v(yk6Var);
            }
        } else {
            c0vVar = new c0v(yk6Var);
        }
        c0v c0vVar2 = c0vVar;
        Object obj = c0vVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c0vVar2.i;
        if (i2 == 0) {
            hzg.W(obj);
            Float f = new Float(0.0f);
            j210 j210VarO0 = uq50.o0(500, 0, null, 6);
            c0vVar2.i = 1;
            if (hb1.b(hb1Var, f, j210VarO0, null, c0vVar2, 12) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    public static final void g(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(193400404);
        int i2 = i | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ss4.i.a(new bpy(R.string.activity_video_delete_title), new tb60(new bpy(R.string.delete), function0), new tb60(new bpy(R.string.cancel), function1), null, null, new bpy(R.string.activity_video_delete_message), null, function1, null, null, wceVar, (i2 << 18) & 29360128, 0, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hqc(function0, function1, i, (byte) 10);
        }
    }

    public static final void h(final int i, final int i2, rk5 rk5Var, final o7l o7lVar, final boolean z) {
        int i3;
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1828970871);
        if ((i & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (wceVar.h(o7lVar) ? 32 : 16);
        }
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            if (i5 != 0) {
                o7lVar = l7lVar;
            }
            ka3 ka3Var = jy9.f;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            if (z) {
                wceVar.F0(-909899264);
                wceVar.F0(-85929308);
                o7lVarE = phw.g(o7lVarE, yg8.w(wceVar, R.dimen.space_200));
                wceVar.w(false);
                wceVar.w(false);
            } else {
                wceVar.F0(-909878525);
                wceVar.w(false);
            }
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarG, hz8.d.d(wceVar), bb20.k), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: pdu
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    aij.h(p45.i0(i | 1), i2, (rk5) obj, o7lVar, z);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void i(zjo zjoVar, final Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        hb1 hb1Var;
        Object dpuVar;
        pk5 pk5Var;
        final byte b;
        Object obj;
        final byte b2;
        Object obj2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-76062546);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(zjoVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            int i4 = zjoVar.d;
            List list = zjoVar.c.b;
            boolean zF = wceVar.f(list.size()) | wceVar.f(i4);
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            Object obj3 = objO0;
            if (zF || objO0 == pk5Var2) {
                fqw fqwVarA = b.a(i4 / list.size());
                wceVar.R0(fqwVarA);
                obj3 = fqwVarA;
            }
            final fqw fqwVar = (fqw) obj3;
            Object objO1 = wceVar.o0();
            Object obj4 = objO1;
            if (objO1 == pk5Var2) {
                hb1 hb1VarA = cn3.a(fqwVar.g());
                wceVar.R0(hb1VarA);
                obj4 = hb1VarA;
            }
            hb1 hb1Var2 = (hb1) obj4;
            Boolean boolValueOf = Boolean.valueOf(zjoVar.e);
            Integer numValueOf = Integer.valueOf(i4);
            int i5 = i3 & 14;
            boolean zH = (i5 == 4) | wceVar.h(fqwVar);
            Object objO2 = wceVar.o0();
            Continuation continuation = null;
            Object obj5 = objO2;
            if (zH || objO2 == pk5Var2) {
                jit jitVar = new jit(zjoVar, fqwVar, continuation, (byte) 17);
                wceVar.R0(jitVar);
                obj5 = jitVar;
            }
            isg.m(boolValueOf, numValueOf, (Function2) obj5, wceVar);
            Float fValueOf = Float.valueOf(fqwVar.g());
            boolean zH2 = (i5 == 4) | wceVar.h(fqwVar) | wceVar.j(hb1Var2);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var2) {
                hb1Var = hb1Var2;
                pk5Var = pk5Var2;
                dpuVar = new dpu((Object) zjoVar, (Object) hb1Var, (Object) fqwVar, continuation, (byte) 2);
                wceVar.R0(dpuVar);
            } else {
                hb1Var = hb1Var2;
                dpuVar = objO3;
                pk5Var = pk5Var2;
            }
            isg.k(wceVar, fValueOf, (Function2) dpuVar);
            boolean zF2 = wceVar.f(list.size());
            Object objO4 = wceVar.o0();
            Object obj6 = objO4;
            if (zF2 || objO4 == pk5Var) {
                k49 k49VarB = pqw.b(new lju(zjoVar, (byte) 11));
                wceVar.R0(k49VarB);
                obj6 = k49VarB;
            }
            final w5x w5xVar = (w5x) obj6;
            String str = uq50.d0(wceVar, R.string.accessibility_scrub_bar_content_description) + ((yjo) list.get(ixr.e(i4, ixr.l(0, ((Number) w5xVar.getValue()).intValue())))).b.b(wceVar);
            float fFloatValue = ((Number) hb1Var.e()).floatValue();
            boolean zH3 = wceVar.h(fqwVar) | wceVar.h(w5xVar);
            int i6 = i3 & SyslogConstants.LOG_ALERT;
            boolean z = zH3 | (i6 == 32);
            Object objO5 = wceVar.o0();
            if (z || objO5 == pk5Var) {
                b = 0;
                Function1 function2 = new Function1() { // from class: wzu
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj7) {
                        byte b3 = b;
                        w5x w5xVar2 = w5xVar;
                        fqw fqwVar2 = fqwVar;
                        Function1 function3 = function1;
                        float fFloatValue2 = ((Float) obj7).floatValue();
                        switch (b3) {
                            case 0:
                                fqwVar2.h(((Number) ixr.h(Float.valueOf(fqwVar2.g() + fFloatValue2), new or4(0.0f, 1.0f))).floatValue());
                                function3.invoke(new lmo(ixr.e(gmk.b(fqwVar2.g() * ((Number) w5xVar2.getValue()).intValue()), ixr.l(0, ((Number) w5xVar2.getValue()).intValue()))));
                                break;
                            default:
                                int iE = ixr.e(gmk.b((fqwVar2.g() + fFloatValue2) * ((Number) w5xVar2.getValue()).intValue()), ixr.l(0, ((Number) w5xVar2.getValue()).intValue()));
                                fqwVar2.h(iE / ((Number) w5xVar2.getValue()).intValue());
                                function3.invoke(new kmo(iE));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(function2);
                obj = function2;
            } else {
                b = 0;
                obj = objO5;
            }
            Function1 function3 = (Function1) obj;
            int i7 = (wceVar.h(fqwVar) ? 1 : 0) | (wceVar.h(w5xVar) ? 1 : 0) | (i6 == 32 ? (byte) 1 : b);
            Object objO6 = wceVar.o0();
            if (i7 != 0 || objO6 == pk5Var) {
                b2 = 1;
                Function1 function4 = new Function1() { // from class: wzu
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj7) {
                        byte b3 = b2;
                        w5x w5xVar2 = w5xVar;
                        fqw fqwVar2 = fqwVar;
                        Function1 function5 = function1;
                        float fFloatValue2 = ((Float) obj7).floatValue();
                        switch (b3) {
                            case 0:
                                fqwVar2.h(((Number) ixr.h(Float.valueOf(fqwVar2.g() + fFloatValue2), new or4(0.0f, 1.0f))).floatValue());
                                function5.invoke(new lmo(ixr.e(gmk.b(fqwVar2.g() * ((Number) w5xVar2.getValue()).intValue()), ixr.l(0, ((Number) w5xVar2.getValue()).intValue()))));
                                break;
                            default:
                                int iE = ixr.e(gmk.b((fqwVar2.g() + fFloatValue2) * ((Number) w5xVar2.getValue()).intValue()), ixr.l(0, ((Number) w5xVar2.getValue()).intValue()));
                                fqwVar2.h(iE / ((Number) w5xVar2.getValue()).intValue());
                                function5.invoke(new kmo(iE));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(function4);
                obj2 = function4;
            } else {
                b2 = 1;
                obj2 = objO6;
            }
            Function1 function5 = (Function1) obj2;
            int i8 = (wceVar.h(fqwVar) ? 1 : 0) | (wceVar.h(w5xVar) ? 1 : 0);
            if (i6 != 32) {
                b2 = 0;
            }
            int i9 = i8 | b2;
            Object objO7 = wceVar.o0();
            Object obj7 = objO7;
            if (i9 != 0 || objO7 == pk5Var) {
                wrr wrrVar = new wrr(function1, fqwVar, w5xVar, HttpConstants.CR);
                wceVar.R0(wrrVar);
                obj7 = wrrVar;
            }
            e(fFloatValue, function3, function5, (Function0) obj7, str, o7lVar, wceVar, (i3 << 9) & 458752);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((byte) 12, i, o7lVar, (Object) zjoVar, (Object) function1);
        }
    }

    public static final void j(final String str, final String str2, final String str3, final boolean z, final Function0 function0, final o7l o7lVar, rk5 rk5Var, final int i) {
        ufx ufxVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(763663418);
        int i2 = (wceVar.h(str) ? 4 : 2) | i | (wceVar.h(str2) ? 32 : 16) | (wceVar.h(str3) ? 256 : 128);
        if ((i & 3072) == 0) {
            i2 |= wceVar.i(z) ? 2048 : 1024;
        }
        int i3 = i2 | (wceVar.j(function0) ? 16384 : 8192) | (wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            mx8 mx8Var = zfx.a;
            bbt bbtVar = z ? gz8.d : dz8.d;
            bbt bbtVar2 = z ? py8.d : ry8.d;
            if (z) {
                ufxVar = str == null ? o29.d : l29.d;
            } else {
                ufxVar = c29.d;
            }
            ufx ufxVar2 = ufxVar;
            zfx.b.getClass();
            j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            o7l o7lVarG = phw.g(o7lVar, y29.u);
            float f = y29.l;
            o7l o7lVarH0 = ut3.H0(androidx.compose.foundation.b.c(uq50.m(yg8.n(hzg.i(o7lVarG, pwt.b(f)), bbtVar2.a(wceVar, 0).a, bb20.k), 1.0f, bbtVar.a(wceVar, 0).a, pwt.b(f)), z, str3, null, function0, 12), y29.D, 0.0f, 2);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.C(dpy.f(str == null ? str2 : str), tiy.Size150, new uvh(1.0f, true), null, null, ufxVar2, 2, 1, null, wceVar, 14155824, 0, 792);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            wceVar = wceVar;
            ofjVar.o(bx8.x, null, null, m8g.ExtraSmall, ufxVar2, wceVar, 3120, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: cw00
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    aij.j(str, str2, str3, z, function0, o7lVar, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void k(f1x f1xVar, rk5 rk5Var, int i) {
        fk3 fk3Var;
        boolean z;
        fk3 fk3Var2;
        ka3 ka3Var = jy9.d;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2079544502);
        int i2 = (wceVar.j(f1xVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            List list = f1xVar.a;
            d1x d1xVar = (d1x) CollectionsKt.W(0, list);
            n6p n6pVar = d1xVar != null ? d1xVar.c : null;
            d1x d1xVar2 = (d1x) CollectionsKt.W(1, list);
            n6p n6pVar2 = d1xVar2 != null ? d1xVar2.c : null;
            d1x d1xVar3 = (d1x) CollectionsKt.W(2, list);
            n6p n6pVar3 = d1xVar3 != null ? d1xVar3.c : null;
            d1x d1xVar4 = (d1x) CollectionsKt.W(3, list);
            n6p n6pVar4 = d1xVar4 != null ? d1xVar4.c : null;
            d1x d1xVar5 = (d1x) CollectionsKt.W(4, list);
            n6p n6pVar5 = d1xVar5 != null ? d1xVar5.c : null;
            l7l l7lVar = l7l.b;
            o7l o7lVarQ0 = ln1.q0(phw.d(l7lVar, 1.0f), 0.0f, 28.0f, 1);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarQ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            fk3 fk3Var3 = fk3.a;
            if (n6pVar == null) {
                wceVar.F0(791173341);
                z = false;
                wceVar.w(false);
                fk3Var = fk3Var3;
            } else {
                fk3Var = fk3Var3;
                p9q.n(n6pVar, fk3Var3.a(ln1.p0(a930.P(jwo.d(wceVar, -667214940, 275, wceVar, l7lVar), -15.0f), -42.0f, 8.0f), jy9.f), false, wceVar, 0, 6);
                z = false;
                wceVar.w(false);
            }
            if (n6pVar2 == null) {
                wceVar.F0(791331038);
                wceVar.w(z);
                fk3Var2 = fk3Var;
            } else {
                fk3 fk3Var4 = fk3Var;
                n6p n6pVar6 = n6pVar2;
                fk3Var2 = fk3Var4;
                p9q.n(n6pVar6, fk3Var4.a(ln1.p0(a930.P(jwo.d(wceVar, -667209853, 275, wceVar, l7lVar), -15.0f), -52.0f, -24.0f), ka3Var), false, wceVar, 0, 6);
                z = false;
                wceVar.w(false);
            }
            if (n6pVar3 == null) {
                wceVar.F0(791487774);
                wceVar.w(z);
            } else {
                p9q.n(n6pVar3, fk3Var2.a(ln1.p0(a930.P(jwo.d(wceVar, -667204797, 275, wceVar, l7lVar), 15.0f), 64.0f, -32.0f), ka3Var), false, wceVar, 0, 6);
                z = false;
                wceVar.w(false);
            }
            if (n6pVar4 == null) {
                wceVar.F0(791644417);
                wceVar.w(z);
            } else {
                p9q.n(n6pVar4, fk3Var2.a(ln1.p0(a930.P(jwo.d(wceVar, -667199744, 275, wceVar, l7lVar), 15.0f), 4.0f, 16.0f), jy9.g), false, wceVar, 0, 6);
                z = false;
                wceVar.w(false);
            }
            if (n6pVar5 == null) {
                wceVar.F0(791798270);
                wceVar.w(z);
            } else {
                p9q.n(n6pVar5, fk3Var2.a(ln1.p0(a930.P(jwo.d(wceVar, -667194781, 275, wceVar, l7lVar), -15.0f), 24.0f, 32.0f), jy9.h), false, wceVar, 0, 6);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sau(f1xVar, i, (byte) 28);
        }
    }

    public static final void l(final p72 p72Var, final String str, final o7l o7lVar, final Function1 function1, final Function1 function2, final zy zyVar, final zh6 zh6Var, final int i, final gh5 gh5Var, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        Function1 function3;
        int i5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-605638725);
        if ((i2 & 14) == 0) {
            i4 = (wceVar.h(p72Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & SyslogConstants.LOG_ALERT) == 0) {
            i4 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i4 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            function3 = function1;
            i4 |= wceVar.j(function3) ? 2048 : 1024;
        } else {
            function3 = function1;
        }
        if ((57344 & i2) == 0) {
            i4 |= wceVar.j(function2) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i4 |= wceVar.h(zyVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((3670016 & i2) == 0) {
            i4 |= wceVar.h(zh6Var) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((29360128 & i2) == 0) {
            i4 |= wceVar.e(1.0f) ? 8388608 : 4194304;
        }
        if ((234881024 & i2) == 0) {
            i4 |= wceVar.h(null) ? 67108864 : 33554432;
        }
        if ((1879048192 & i2) == 0) {
            i4 |= wceVar.f(i) ? 536870912 : 268435456;
        }
        byte b = 1;
        if ((i3 & 14) == 0) {
            i5 = i3 | (wceVar.i(true) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & SyslogConstants.LOG_ALERT) == 0) {
            i5 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        int i6 = i5;
        if ((1533916891 & i4) == 306783378 && (i6 & 91) == 18 && wceVar.W()) {
            wceVar.w0();
        } else {
            rcg rcgVarB = kb20.b(p72Var.a, zh6Var, wceVar);
            int i7 = i4 >> 6;
            int i8 = i4 >> 12;
            n72 n72VarN = e78.N(rcgVarB, p72Var.c, function3, function2, zh6Var, i, null, wceVar, 64);
            rhw rhwVar = rcgVarB.w;
            if (rhwVar instanceof i96) {
                wceVar.G0(-2079329304);
                e250.c(o7lVar, zyVar, true, szr.p(-888190719, wceVar, new xgx(rhwVar, gh5Var, n72VarN, str, zyVar, zh6Var)), wceVar, (i7 & 14) | 3456 | (i8 & SyslogConstants.LOG_ALERT), 0);
                wceVar.w(false);
            } else {
                wceVar.G0(-2080018031);
                int i9 = (i7 & 14) | 384 | (i8 & SyslogConstants.LOG_ALERT);
                wceVar.G0(733328855);
                uj3 uj3VarE = rj3.e(zyVar, true, wceVar, ((i9 >> 3) & 14) | 48);
                wceVar.G0(-1323940314);
                int iQ0 = al6.q0(wceVar);
                q2q q2qVarP = wceVar.p();
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                gh5 gh5Var2 = new gh5(true, -511438721, new ac1(o7lVar, b));
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, uj3VarE, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                wa1 wa1Var = ik5.j;
                if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                    u.z(iQ0, wceVar, iQ0, wa1Var);
                }
                gh5Var2.invoke(new fiw(wceVar), wceVar, 0);
                wceVar.G0(2058660585);
                gh5Var.invoke(new f2s(fk3.a, n72VarN, str, zyVar, zh6Var), wceVar, Integer.valueOf(i6 & SyslogConstants.LOG_ALERT));
                wceVar.w(false);
                wceVar.w(true);
                wceVar.w(false);
                wceVar.w(false);
                wceVar.w(false);
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: wgx
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    aij.l(p72Var, str, o7lVar, function1, function2, zyVar, zh6Var, i, gh5Var, (rk5) obj, p45.i0(i2 | 1), p45.i0(i3));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:45:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:53:0x00af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x0110  */
    /* JADX WARN: Code duplicated, block: B:64:0x011b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0133  */
    /* JADX WARN: Code duplicated, block: B:71:0x0145  */
    /* JADX WARN: Code duplicated, block: B:75:0x0156  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void m(final f2s f2sVar, o7l o7lVar, b2p b2pVar, String str, zy zyVar, zh6 zh6Var, float f, boolean z, rk5 rk5Var, final int i, final int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        final o7l o7lVar3;
        final b2p b2pVar2;
        final String str2;
        zy zyVar2;
        zh6 zh6Var2;
        float f2;
        boolean z2;
        o7l o7lVarJ;
        int iQ0;
        vuh vuhVar;
        wa1 wa1Var;
        final zy zyVar3;
        final zh6 zh6Var3;
        final float f3;
        final boolean z3;
        f6s f6sVarE;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(880638523);
        if ((i & 14) == 0) {
            i3 = (wceVar.h(f2sVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 1;
        if (i5 == 0) {
            if ((i & SyslogConstants.LOG_ALERT) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i4 = i3 | 128;
            if ((i & 7168) == 0) {
                i4 = i3 | 1152;
            }
            if ((57344 & i) == 0) {
                i4 |= 8192;
            }
            if ((458752 & i) == 0) {
                i4 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            if ((3670016 & i) == 0) {
                i4 |= 524288;
            }
            if ((29360128 & i) == 0) {
                i4 |= 4194304;
            }
            if ((234881024 & i) == 0) {
                i4 |= 33554432;
            }
            if ((191739611 & i4) == 38347922 || !wceVar.W()) {
                wceVar.y0();
                if ((i & 1) != 0 || wceVar.R()) {
                    if (i5 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    b2pVar2 = f2sVar.b;
                    str2 = f2sVar.c;
                    zyVar2 = f2sVar.d;
                    zh6Var2 = f2sVar.e;
                    f2sVar.getClass();
                    f2sVar.getClass();
                    f2sVar.getClass();
                    f2 = 1.0f;
                    z2 = true;
                } else {
                    wceVar.w0();
                    b2pVar2 = b2pVar;
                    zyVar2 = zyVar;
                    zh6Var2 = zh6Var;
                    f2 = f;
                    z2 = z;
                    o7lVar3 = o7lVar2;
                    str2 = str;
                }
                wceVar.x();
                b2s b2sVar = kb20.b;
                if (str2 != null) {
                    o7lVarJ = yhv.c(o7lVar3, false, new agy(str2, (byte) 18));
                } else {
                    o7lVarJ = o7lVar3;
                }
                if (z2) {
                    o7lVarJ = hzg.j(o7lVarJ);
                }
                o7l o7lVarD = o7lVarJ.d(new ph6(b2pVar2, zyVar2, zh6Var2, f2));
                xx xxVar = xx.l;
                wceVar.G0(544976794);
                iQ0 = al6.q0(wceVar);
                o7l o7lVarF = e78.F(wceVar, o7lVarD);
                q2q q2qVarP = wceVar.p();
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.G0(1405779621);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(new dcs((Object) vuhVar, (byte) 14));
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, xxVar, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.f(wceVar, o7lVarF, ik5.d);
                wa1Var = ik5.j;
                if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                    u.z(iQ0, wceVar, iQ0, wa1Var);
                }
                jwo.r(wceVar, true, false, false);
                zyVar3 = zyVar2;
                zh6Var3 = zh6Var2;
                f3 = f2;
                z3 = z2;
            } else {
                wceVar.w0();
                b2pVar2 = b2pVar;
                zyVar3 = zyVar;
                zh6Var3 = zh6Var;
                f3 = f;
                z3 = z;
                o7lVar3 = o7lVar2;
                str2 = str;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: vgx
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        aij.m(f2sVar, o7lVar3, b2pVar2, str2, zyVar3, zh6Var3, f3, z3, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 48;
        o7lVar2 = o7lVar;
        i4 = i3 | 128;
        if ((i & 7168) == 0) {
            i4 = i3 | 1152;
        }
        if ((57344 & i) == 0) {
            i4 |= 8192;
        }
        if ((458752 & i) == 0) {
            i4 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((3670016 & i) == 0) {
            i4 |= 524288;
        }
        if ((29360128 & i) == 0) {
            i4 |= 4194304;
        }
        if ((234881024 & i) == 0) {
            i4 |= 33554432;
        }
        if ((191739611 & i4) == 38347922) {
            wceVar.y0();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                b2pVar2 = f2sVar.b;
                str2 = f2sVar.c;
                zyVar2 = f2sVar.d;
                zh6Var2 = f2sVar.e;
                f2sVar.getClass();
                f2sVar.getClass();
                f2sVar.getClass();
                f2 = 1.0f;
                z2 = true;
            } else {
                if (i5 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                b2pVar2 = f2sVar.b;
                str2 = f2sVar.c;
                zyVar2 = f2sVar.d;
                zh6Var2 = f2sVar.e;
                f2sVar.getClass();
                f2sVar.getClass();
                f2sVar.getClass();
                f2 = 1.0f;
                z2 = true;
            }
            wceVar.x();
            b2s b2sVar2 = kb20.b;
            if (str2 != null) {
                o7lVarJ = yhv.c(o7lVar3, false, new agy(str2, (byte) 18));
            } else {
                o7lVarJ = o7lVar3;
            }
            if (z2) {
                o7lVarJ = hzg.j(o7lVarJ);
            }
            o7l o7lVarD2 = o7lVarJ.d(new ph6(b2pVar2, zyVar2, zh6Var2, f2));
            xx xxVar2 = xx.l;
            wceVar.G0(544976794);
            iQ0 = al6.q0(wceVar);
            o7l o7lVarF2 = e78.F(wceVar, o7lVarD2);
            q2q q2qVarP2 = wceVar.p();
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.G0(1405779621);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(new dcs((Object) vuhVar, (byte) 14));
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, xxVar2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            wa1Var = ik5.j;
            if (wceVar.S) {
                u.z(iQ0, wceVar, iQ0, wa1Var);
            } else {
                u.z(iQ0, wceVar, iQ0, wa1Var);
            }
            jwo.r(wceVar, true, false, false);
            zyVar3 = zyVar2;
            zh6Var3 = zh6Var2;
            f3 = f2;
            z3 = z2;
        } else {
            wceVar.y0();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                b2pVar2 = f2sVar.b;
                str2 = f2sVar.c;
                zyVar2 = f2sVar.d;
                zh6Var2 = f2sVar.e;
                f2sVar.getClass();
                f2sVar.getClass();
                f2sVar.getClass();
                f2 = 1.0f;
                z2 = true;
            } else {
                if (i5 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                b2pVar2 = f2sVar.b;
                str2 = f2sVar.c;
                zyVar2 = f2sVar.d;
                zh6Var2 = f2sVar.e;
                f2sVar.getClass();
                f2sVar.getClass();
                f2sVar.getClass();
                f2 = 1.0f;
                z2 = true;
            }
            wceVar.x();
            b2s b2sVar3 = kb20.b;
            if (str2 != null) {
                o7lVarJ = yhv.c(o7lVar3, false, new agy(str2, (byte) 18));
            } else {
                o7lVarJ = o7lVar3;
            }
            if (z2) {
                o7lVarJ = hzg.j(o7lVarJ);
            }
            o7l o7lVarD3 = o7lVarJ.d(new ph6(b2pVar2, zyVar2, zh6Var2, f2));
            xx xxVar3 = xx.l;
            wceVar.G0(544976794);
            iQ0 = al6.q0(wceVar);
            o7l o7lVarF3 = e78.F(wceVar, o7lVarD3);
            q2q q2qVarP3 = wceVar.p();
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.G0(1405779621);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(new dcs((Object) vuhVar, (byte) 14));
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, xxVar3, ik5.g);
            h7z.f(wceVar, q2qVarP3, ik5.f);
            h7z.f(wceVar, o7lVarF3, ik5.d);
            wa1Var = ik5.j;
            if (wceVar.S) {
                u.z(iQ0, wceVar, iQ0, wa1Var);
            } else {
                u.z(iQ0, wceVar, iQ0, wa1Var);
            }
            jwo.r(wceVar, true, false, false);
            zyVar3 = zyVar2;
            zh6Var3 = zh6Var2;
            f3 = f2;
            z3 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: vgx
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    aij.m(f2sVar, o7lVar3, b2pVar2, str2, zyVar3, zh6Var3, f3, z3, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void n(int i, rk5 rk5Var, o7l o7lVar, Function0 function0, boolean z) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-54106611);
        int i2 = (wceVar.i(z) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            int i3 = i2 << 3;
            jy9.r.y(new bpy(R.string.tagalong_drawer_cta_tag_pet), null, function0, o7lVar, null, z, false, null, null, 0, 0, wceVar, (i3 & 7168) | (i3 & 896) | 48 | ((i2 << 15) & 458752), 4048);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new moh(z, function0, o7lVar, i, (byte) 4);
        }
    }

    public static final void o(fxz fxzVar, t2v t2vVar, Function0 function0, Function0 function1, Function0 function2, Function1 function3, Function0 function4, Function0 function5, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        boolean z;
        fxzVar.getClass();
        t2vVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-450670598);
        int i2 = i | (wceVar2.h(fxzVar) ? 4 : 2) | (wceVar2.h(t2vVar) ? 32 : 16) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function2) ? 16384 : 8192) | (wceVar2.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function5) ? 8388608 : 4194304) | (wceVar2.h(o7lVar) ? 67108864 : 33554432);
        if (wceVar2.t0(i2 & 1, (38347923 & i2) != 38347922)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                roz rozVar = new roz(new soz(function3), function2, function3);
                wceVar2.R0(rozVar);
                objO0 = rozVar;
            }
            roz rozVar2 = (roz) objO0;
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = pqw.b(new eaw(function5, (byte) 11));
                wceVar2.R0(objO1);
            }
            w5x w5xVar = (w5x) objO1;
            boolean zI = wceVar2.i(((Boolean) function0.invoke()).booleanValue()) | wceVar2.i(((Boolean) w5xVar.getValue()).booleanValue());
            Object objO2 = wceVar2.o0();
            if (zI || objO2 == pk5Var) {
                objO2 = pqw.b(new hny((Object) function0, (Object) w5xVar, (byte) 9));
                wceVar2.R0(objO2);
            }
            w5x w5xVar2 = (w5x) objO2;
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar2);
            boolean zBooleanValue = ((Boolean) w5xVar.getValue()).booleanValue();
            o7l o7lVarX = l7l.b;
            if (zBooleanValue) {
                o7lVarX = owx.a(o7lVarX, Unit.a, es6.p);
            }
            if (((Boolean) w5xVar2.getValue()).booleanValue()) {
                owt owtVarB = pwt.b(0.0f);
                o7lVarX.getClass();
                z = false;
                o7lVarX = isg.X(o7lVarX, 8.0f, owtVarB, false, 28);
            } else {
                z = false;
            }
            boolean zG = wceVar2.g(jD) | ((i2 & 29360128) == 8388608 ? true : z);
            Object objO3 = wceVar2.o0();
            if (zG || objO3 == pk5Var) {
                objO3 = new bz0(jD, (Object) function5, (byte) 20);
                wceVar2.R0(objO3);
            }
            o7l o7lVarX2 = yg8.x(o7lVarX, (Function1) objO3);
            zfx.b.getClass();
            voz.c(fxzVar, t2vVar, rozVar2, function4, phw.e(ut3.G0(o7lVarX2, y29.G, y29.C), 1.0f), function1, wceVar2, (i2 & 14) | 384 | (i2 & SyslogConstants.LOG_ALERT) | 3072 | (458752 & (i2 << 6)), 0);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rq(fxzVar, t2vVar, function0, function1, function2, function3, function4, function5, o7lVar, i);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void p(fuy fuyVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function1 function2;
        vlf vlfVar = vlf.t;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1365690369);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(fuyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function2 = function1;
            i2 |= wceVar.j(function2) ? 32 : 16;
        } else {
            function2 = function1;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            mx8 mx8Var = zfx.a;
            float fD = vz4.d(x19.d.d(wceVar));
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(fuyVar != null ? fuyVar.a : null, vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(fuyVar != null ? fuyVar.b : null, vlfVar);
                wceVar.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            String strD0 = uq50.d0(wceVar, R.string.trip_assistant_specific_dates_start_label);
            String strD1 = uq50.d0(wceVar, R.string.trip_assistant_specific_dates_end_label);
            boolean zJ = wceVar.j(context) | wceVar.e(fD);
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z = zJ | (i3 == 32);
            Object objO2 = wceVar.o0();
            if (z || objO2 == pk5Var) {
                objO2 = new bw00(context, fD, uhlVar, function2, uhlVar2);
                uhlVar2 = uhlVar2;
                wceVar.R0(objO2);
            }
            Function0 function0 = (Function0) objO2;
            boolean zJ2 = (i3 == 32) | wceVar.j(context) | wceVar.e(fD);
            Object objO3 = wceVar.o0();
            if (zJ2 || objO3 == pk5Var) {
                bw00 bw00Var = new bw00(context, fD, uhlVar, uhlVar2, function1);
                wceVar.R0(bw00Var);
                objO3 = bw00Var;
            }
            Function0 function3 = (Function0) objO3;
            zfx.b.getClass();
            j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            idu iduVarA = hdu.a(j42Var, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            LocalDate localDate = (LocalDate) uhlVar.getValue();
            String strX = localDate != null ? x(localDate) : null;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            j(strX, strD0, strD0, true, function0, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), wceVar, 3072);
            LocalDate localDate2 = (LocalDate) uhlVar2.getValue();
            String strX2 = localDate2 != null ? x(localDate2) : null;
            boolean z2 = ((LocalDate) uhlVar.getValue()) != null;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            j(strX2, strD1, strD1, z2, function3, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(fuyVar, function1, o7lVar, i, (byte) 5);
        }
    }

    public static final LinkedHashMap q(ArrayList arrayList) {
        String str = oqp.c;
        oqp oqpVarE = pk5.E("/", false);
        LinkedHashMap linkedHashMapF = sjk.f(new Pair(oqpVarE, new ve30(oqpVarE, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532)));
        for (ve30 ve30Var : CollectionsKt.B0(arrayList, new lsw((byte) 28))) {
            if (((ve30) linkedHashMapF.put(ve30Var.a, ve30Var)) == null) {
                while (true) {
                    oqp oqpVar = ve30Var.a;
                    oqp oqpVarB = oqpVar.b();
                    if (oqpVarB == null) {
                        break;
                    }
                    ve30 ve30Var2 = (ve30) linkedHashMapF.get(oqpVarB);
                    if (ve30Var2 != null) {
                        ve30Var2.q.add(oqpVar);
                        break;
                    }
                    ve30 ve30Var3 = new ve30(oqpVarB, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                    linkedHashMapF.put(oqpVarB, ve30Var3);
                    ve30Var3.q.add(oqpVar);
                    ve30Var = ve30Var3;
                }
            }
        }
        return linkedHashMapF;
    }

    public static n2s r(ske skeVar, qke qkeVar) {
        qkeVar.getClass();
        long j = skeVar.b;
        float f = qkeVar.b;
        long j2 = skeVar.c;
        long j3 = qkeVar.a;
        long jD = skeVar.d.d();
        long jC = fuu.c(j, f);
        m2s m2sVar = new m2s(j, f);
        long jI = cb60.I(z1o.i(j2, j3) ^ (-9223372034707292160L), fuu.c(j, f));
        if (z1o.d(jI, -9223372034707292160L)) {
            jI = 0;
        }
        return new n2s(true, jC, m2sVar, jI, new z1o(qkeVar.c), jD);
    }

    public static final b2s s(dhw dhwVar) {
        return new b2s(dhwVar);
    }

    public static AccessToken t(Bundle bundle, i7 i7Var, String str) {
        String string;
        bundle.getClass();
        str.getClass();
        Date dateM = bb20.M(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
        ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
        String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        Date dateM2 = bb20.M(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
        if (string2 == null || string2.length() == 0 || (string = bundle.getString("com.facebook.platform.extra.USER_ID")) == null || string.length() == 0) {
            return null;
        }
        return new AccessToken(string2, str, string, stringArrayList, null, null, i7Var, dateM, new Date(), dateM2, bundle.getString("graph_domain"));
    }

    public static AccessToken u(Collection collection, Bundle bundle, i7 i7Var, String str) {
        ArrayList arrayListF;
        ArrayList arrayListF2;
        bundle.getClass();
        str.getClass();
        Date dateM = bb20.M(bundle, "expires_in", new Date());
        String string = bundle.getString("access_token");
        if (string != null) {
            Date dateM2 = bb20.M(bundle, "data_access_expiration_time", new Date(0L));
            String string2 = bundle.getString("granted_scopes");
            if (string2 != null && string2.length() > 0) {
                Object[] array = StringsKt__StringsKt.split$default(string2, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                if (array == null) {
                    k530.j("null cannot be cast to non-null type kotlin.Array<T>");
                    return null;
                }
                String[] strArr = (String[]) array;
                collection = iz4.f(Arrays.copyOf(strArr, strArr.length));
            }
            String string3 = bundle.getString("denied_scopes");
            if (string3 == null || string3.length() <= 0) {
                arrayListF = null;
            } else {
                Object[] array2 = StringsKt__StringsKt.split$default(string3, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                if (array2 == null) {
                    k530.j("null cannot be cast to non-null type kotlin.Array<T>");
                    return null;
                }
                String[] strArr2 = (String[]) array2;
                arrayListF = iz4.f(Arrays.copyOf(strArr2, strArr2.length));
            }
            String string4 = bundle.getString("expired_scopes");
            if (string4 == null || string4.length() <= 0) {
                arrayListF2 = null;
            } else {
                Object[] array3 = StringsKt__StringsKt.split$default(string4, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                if (array3 == null) {
                    k530.j("null cannot be cast to non-null type kotlin.Array<T>");
                    return null;
                }
                String[] strArr3 = (String[]) array3;
                arrayListF2 = iz4.f(Arrays.copyOf(strArr3, strArr3.length));
            }
            if (!bb20.c0(string)) {
                return new AccessToken(string, str, E(bundle.getString("signed_request")), collection, arrayListF, arrayListF2, i7Var, dateM, new Date(), dateM2, bundle.getString("graph_domain"));
            }
        }
        return null;
    }

    public static AuthenticationToken v(Bundle bundle, String str) {
        bundle.getClass();
        String string = bundle.getString("id_token");
        if (string == null || string.length() == 0 || str == null || str.length() == 0) {
            return null;
        }
        try {
            return new AuthenticationToken(string, str);
        } catch (Exception e) {
            throw new FacebookException(e.getMessage(), e);
        }
    }

    public static PointF w(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        float x = 0.0f;
        float y = 0.0f;
        for (int i = 0; i < pointerCount; i++) {
            x += motionEvent.getX(i);
            y += motionEvent.getY(i);
        }
        float f = pointerCount;
        return new PointF(x / f, y / f);
    }

    public static final String x(LocalDate localDate) {
        String str = localDate.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(Locale.getDefault()));
        str.getClass();
        return str;
    }

    public static final boolean y(int i, int i2) {
        return i == i2;
    }

    public static final String z(int i) {
        StringBuilder sb = new StringBuilder("0x");
        String string = Integer.toString(i, CharsKt.checkRadix(16));
        string.getClass();
        sb.append(string);
        return sb.toString();
    }

    public abstract sy0 L(cyk cykVar);

    public long U() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
