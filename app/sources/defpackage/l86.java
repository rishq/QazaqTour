package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.common.logger.LogPriority;
import com.mapbox.maps.MapView;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l86 {
    public static final int[] h = {0, 4, 8};
    public static final SparseIntArray i;
    public static final SparseIntArray j;
    public String a;
    public String b = "";
    public String[] c = new String[0];
    public int d = 0;
    public final HashMap e = new HashMap();
    public boolean f = true;
    public final HashMap g = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        i = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        j = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(SyslogConstants.LOG_AUDIT, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(SyslogConstants.LOG_ALERT, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(SyslogConstants.LOG_CLOCK, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(SyslogConstants.LOG_AUDIT, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static g86 d(Context context, XmlResourceParser xmlResourceParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        g86 g86Var = new g86();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, dwr.c);
        p(g86Var, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return g86Var;
    }

    public static int[] g(Barrier barrier, String str) {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < strArrSplit.length) {
            String strTrim = strArrSplit[i2].trim();
            Object obj = null;
            try {
                iIntValue = xur.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                if (strTrim != null) {
                    HashMap map = constraintLayout.n;
                    if (map != null && map.containsKey(strTrim)) {
                        obj = constraintLayout.n.get(strTrim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i3] = iIntValue;
            i2++;
            i3++;
        }
        return i3 != strArrSplit.length ? Arrays.copyOf(iArr, i3) : iArr;
    }

    public static g86 h(Context context, AttributeSet attributeSet, boolean z) {
        g86 g86Var = new g86();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? dwr.c : dwr.a);
        if (z) {
            p(g86Var, typedArrayObtainStyledAttributes);
        } else {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            int i2 = 0;
            while (true) {
                h86 h86Var = g86Var.e;
                if (i2 < indexCount) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i2);
                    j86 j86Var = g86Var.c;
                    k86 k86Var = g86Var.f;
                    i86 i86Var = g86Var.d;
                    if (index != 1 && 23 != index && 24 != index) {
                        i86Var.a = true;
                        h86Var.b = true;
                        j86Var.a = true;
                        k86Var.a = true;
                    }
                    SparseIntArray sparseIntArray = i;
                    switch (sparseIntArray.get(index)) {
                        case 1:
                            h86Var.q = m(typedArrayObtainStyledAttributes, index, h86Var.q);
                            break;
                        case 2:
                            h86Var.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.J);
                            break;
                        case 3:
                            h86Var.p = m(typedArrayObtainStyledAttributes, index, h86Var.p);
                            break;
                        case 4:
                            h86Var.o = m(typedArrayObtainStyledAttributes, index, h86Var.o);
                            break;
                        case 5:
                            h86Var.z = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            h86Var.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, h86Var.D);
                            break;
                        case 7:
                            h86Var.E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, h86Var.E);
                            break;
                        case 8:
                            h86Var.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.K);
                            break;
                        case 9:
                            h86Var.w = m(typedArrayObtainStyledAttributes, index, h86Var.w);
                            break;
                        case 10:
                            h86Var.v = m(typedArrayObtainStyledAttributes, index, h86Var.v);
                            break;
                        case 11:
                            h86Var.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.Q);
                            break;
                        case 12:
                            h86Var.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.R);
                            break;
                        case 13:
                            h86Var.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.N);
                            break;
                        case 14:
                            h86Var.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.P);
                            break;
                        case 15:
                            h86Var.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.S);
                            break;
                        case 16:
                            h86Var.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.O);
                            break;
                        case 17:
                            h86Var.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, h86Var.e);
                            break;
                        case 18:
                            h86Var.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, h86Var.f);
                            break;
                        case 19:
                            h86Var.g = typedArrayObtainStyledAttributes.getFloat(index, h86Var.g);
                            break;
                        case 20:
                            h86Var.x = typedArrayObtainStyledAttributes.getFloat(index, h86Var.x);
                            break;
                        case 21:
                            h86Var.d = typedArrayObtainStyledAttributes.getLayoutDimension(index, h86Var.d);
                            break;
                        case 22:
                            int i3 = typedArrayObtainStyledAttributes.getInt(index, j86Var.b);
                            j86Var.b = i3;
                            j86Var.b = h[i3];
                            break;
                        case 23:
                            h86Var.c = typedArrayObtainStyledAttributes.getLayoutDimension(index, h86Var.c);
                            break;
                        case 24:
                            h86Var.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.G);
                            break;
                        case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                            h86Var.i = m(typedArrayObtainStyledAttributes, index, h86Var.i);
                            break;
                        case ct10.CITYID_FIELD_NUMBER /* 26 */:
                            h86Var.j = m(typedArrayObtainStyledAttributes, index, h86Var.j);
                            break;
                        case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                            h86Var.F = typedArrayObtainStyledAttributes.getInt(index, h86Var.F);
                            break;
                        case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                            h86Var.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.H);
                            break;
                        case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                            h86Var.k = m(typedArrayObtainStyledAttributes, index, h86Var.k);
                            break;
                        case 30:
                            h86Var.l = m(typedArrayObtainStyledAttributes, index, h86Var.l);
                            break;
                        case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                            h86Var.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.L);
                            break;
                        case 32:
                            h86Var.t = m(typedArrayObtainStyledAttributes, index, h86Var.t);
                            break;
                        case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                            h86Var.u = m(typedArrayObtainStyledAttributes, index, h86Var.u);
                            break;
                        case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                            h86Var.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.I);
                            break;
                        case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                            h86Var.n = m(typedArrayObtainStyledAttributes, index, h86Var.n);
                            break;
                        case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                            h86Var.m = m(typedArrayObtainStyledAttributes, index, h86Var.m);
                            break;
                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                            h86Var.y = typedArrayObtainStyledAttributes.getFloat(index, h86Var.y);
                            break;
                        case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                            g86Var.a = typedArrayObtainStyledAttributes.getResourceId(index, g86Var.a);
                            break;
                        case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                            h86Var.V = typedArrayObtainStyledAttributes.getFloat(index, h86Var.V);
                            break;
                        case 40:
                            h86Var.U = typedArrayObtainStyledAttributes.getFloat(index, h86Var.U);
                            break;
                        case 41:
                            h86Var.W = typedArrayObtainStyledAttributes.getInt(index, h86Var.W);
                            break;
                        case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                            h86Var.X = typedArrayObtainStyledAttributes.getInt(index, h86Var.X);
                            break;
                        case ct10.UUID_FIELD_NUMBER /* 43 */:
                            j86Var.d = typedArrayObtainStyledAttributes.getFloat(index, j86Var.d);
                            break;
                        case 44:
                            k86Var.m = true;
                            k86Var.n = typedArrayObtainStyledAttributes.getDimension(index, k86Var.n);
                            break;
                        case 45:
                            k86Var.c = typedArrayObtainStyledAttributes.getFloat(index, k86Var.c);
                            break;
                        case 46:
                            k86Var.d = typedArrayObtainStyledAttributes.getFloat(index, k86Var.d);
                            break;
                        case 47:
                            k86Var.e = typedArrayObtainStyledAttributes.getFloat(index, k86Var.e);
                            break;
                        case 48:
                            k86Var.f = typedArrayObtainStyledAttributes.getFloat(index, k86Var.f);
                            break;
                        case 49:
                            k86Var.g = typedArrayObtainStyledAttributes.getDimension(index, k86Var.g);
                            break;
                        case 50:
                            k86Var.h = typedArrayObtainStyledAttributes.getDimension(index, k86Var.h);
                            break;
                        case 51:
                            k86Var.j = typedArrayObtainStyledAttributes.getDimension(index, k86Var.j);
                            break;
                        case 52:
                            k86Var.k = typedArrayObtainStyledAttributes.getDimension(index, k86Var.k);
                            break;
                        case 53:
                            k86Var.l = typedArrayObtainStyledAttributes.getDimension(index, k86Var.l);
                            break;
                        case 54:
                            h86Var.Y = typedArrayObtainStyledAttributes.getInt(index, h86Var.Y);
                            break;
                        case 55:
                            h86Var.Z = typedArrayObtainStyledAttributes.getInt(index, h86Var.Z);
                            break;
                        case SyslogConstants.LOG_NEWS /* 56 */:
                            h86Var.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.a0);
                            break;
                        case 57:
                            h86Var.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.b0);
                            break;
                        case 58:
                            h86Var.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.c0);
                            break;
                        case 59:
                            h86Var.d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.d0);
                            break;
                        case MapView.DEFAULT_FPS /* 60 */:
                            k86Var.b = typedArrayObtainStyledAttributes.getFloat(index, k86Var.b);
                            break;
                        case 61:
                            h86Var.A = m(typedArrayObtainStyledAttributes, index, h86Var.A);
                            break;
                        case 62:
                            h86Var.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.B);
                            break;
                        case 63:
                            h86Var.C = typedArrayObtainStyledAttributes.getFloat(index, h86Var.C);
                            break;
                        case 64:
                            i86Var.b = m(typedArrayObtainStyledAttributes, index, i86Var.b);
                            break;
                        case 65:
                            if (typedArrayObtainStyledAttributes.peekValue(index).type != 3) {
                                i86Var.d = tx9.e[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                            } else {
                                i86Var.d = typedArrayObtainStyledAttributes.getString(index);
                            }
                            break;
                        case 66:
                            i86Var.f = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 67:
                            i86Var.h = typedArrayObtainStyledAttributes.getFloat(index, i86Var.h);
                            break;
                        case 68:
                            j86Var.e = typedArrayObtainStyledAttributes.getFloat(index, j86Var.e);
                            break;
                        case 69:
                            h86Var.e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                            h86Var.f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 71:
                            Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                            break;
                        case SyslogConstants.LOG_CRON /* 72 */:
                            h86Var.g0 = typedArrayObtainStyledAttributes.getInt(index, h86Var.g0);
                            break;
                        case 73:
                            h86Var.h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.h0);
                            break;
                        case 74:
                            h86Var.k0 = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 75:
                            h86Var.o0 = typedArrayObtainStyledAttributes.getBoolean(index, h86Var.o0);
                            break;
                        case 76:
                            i86Var.e = typedArrayObtainStyledAttributes.getInt(index, i86Var.e);
                            break;
                        case 77:
                            h86Var.l0 = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 78:
                            j86Var.c = typedArrayObtainStyledAttributes.getInt(index, j86Var.c);
                            break;
                        case 79:
                            i86Var.g = typedArrayObtainStyledAttributes.getFloat(index, i86Var.g);
                            break;
                        case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                            h86Var.m0 = typedArrayObtainStyledAttributes.getBoolean(index, h86Var.m0);
                            break;
                        case 81:
                            h86Var.n0 = typedArrayObtainStyledAttributes.getBoolean(index, h86Var.n0);
                            break;
                        case 82:
                            i86Var.c = typedArrayObtainStyledAttributes.getInteger(index, i86Var.c);
                            break;
                        case 83:
                            k86Var.i = m(typedArrayObtainStyledAttributes, index, k86Var.i);
                            break;
                        case 84:
                            i86Var.j = typedArrayObtainStyledAttributes.getInteger(index, i86Var.j);
                            break;
                        case 85:
                            i86Var.i = typedArrayObtainStyledAttributes.getFloat(index, i86Var.i);
                            break;
                        case 86:
                            int i4 = typedArrayObtainStyledAttributes.peekValue(index).type;
                            if (i4 == 1) {
                                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                i86Var.m = resourceId;
                                if (resourceId != -1) {
                                    i86Var.l = -2;
                                }
                            } else if (i4 != 3) {
                                i86Var.l = typedArrayObtainStyledAttributes.getInteger(index, i86Var.m);
                            } else {
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                i86Var.k = string;
                                if (string.indexOf("/") <= 0) {
                                    i86Var.l = -1;
                                } else {
                                    i86Var.m = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                    i86Var.l = -2;
                                }
                            }
                            break;
                        case 87:
                            Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                            break;
                        case SyslogConstants.LOG_FTP /* 88 */:
                        case 89:
                        case 90:
                        default:
                            Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                            break;
                        case 91:
                            h86Var.r = m(typedArrayObtainStyledAttributes, index, h86Var.r);
                            break;
                        case 92:
                            h86Var.s = m(typedArrayObtainStyledAttributes, index, h86Var.s);
                            break;
                        case 93:
                            h86Var.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.M);
                            break;
                        case 94:
                            h86Var.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, h86Var.T);
                            break;
                        case 95:
                            n(h86Var, typedArrayObtainStyledAttributes, index, 0);
                            break;
                        case SyslogConstants.LOG_NTP /* 96 */:
                            n(h86Var, typedArrayObtainStyledAttributes, index, 1);
                            break;
                        case 97:
                            h86Var.p0 = typedArrayObtainStyledAttributes.getInt(index, h86Var.p0);
                            break;
                    }
                    i2++;
                } else if (h86Var.k0 != null) {
                    h86Var.j0 = null;
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return g86Var;
    }

    public static int m(TypedArray typedArray, int i2, int i3) {
        int resourceId = typedArray.getResourceId(i2, i3);
        return resourceId == -1 ? typedArray.getInt(i2, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    public static void n(Object obj, TypedArray typedArray, int i2, int i3) {
        int dimensionPixelSize;
        f86 f86Var;
        h86 h86Var;
        r76 r76Var;
        int i4 = typedArray.peekValue(i2).type;
        boolean z = true;
        int i5 = 0;
        if (i4 != 3) {
            if (i4 != 5) {
                dimensionPixelSize = typedArray.getInt(i2, 0);
                if (dimensionPixelSize == -4) {
                    i5 = -2;
                } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                    z = false;
                }
                if (obj instanceof r76) {
                    r76Var = (r76) obj;
                    if (i3 == 0) {
                        ((ViewGroup.MarginLayoutParams) r76Var).width = i5;
                        r76Var.W = z;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) r76Var).height = i5;
                        r76Var.X = z;
                        return;
                    }
                }
                if (obj instanceof h86) {
                    h86Var = (h86) obj;
                    if (i3 == 0) {
                        h86Var.c = i5;
                        h86Var.m0 = z;
                        return;
                    } else {
                        h86Var.d = i5;
                        h86Var.n0 = z;
                        return;
                    }
                }
                if (obj instanceof f86) {
                    f86Var = (f86) obj;
                    if (i3 == 0) {
                        f86Var.b(23, i5);
                        f86Var.d(80, z);
                        return;
                    } else {
                        f86Var.b(21, i5);
                        f86Var.d(81, z);
                        return;
                    }
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i2, 0);
            z = false;
            i5 = dimensionPixelSize;
            if (obj instanceof r76) {
                r76Var = (r76) obj;
                if (i3 == 0) {
                    ((ViewGroup.MarginLayoutParams) r76Var).width = i5;
                    r76Var.W = z;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) r76Var).height = i5;
                    r76Var.X = z;
                    return;
                }
            }
            if (obj instanceof h86) {
                h86Var = (h86) obj;
                if (i3 == 0) {
                    h86Var.c = i5;
                    h86Var.m0 = z;
                    return;
                } else {
                    h86Var.d = i5;
                    h86Var.n0 = z;
                    return;
                }
            }
            if (obj instanceof f86) {
                f86Var = (f86) obj;
                if (i3 == 0) {
                    f86Var.b(23, i5);
                    f86Var.d(80, z);
                    return;
                } else {
                    f86Var.b(21, i5);
                    f86Var.d(81, z);
                    return;
                }
            }
            return;
        }
        String string = typedArray.getString(i2);
        if (string == null) {
            return;
        }
        int iIndexOf = string.indexOf(61);
        int length = string.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = string.substring(0, iIndexOf);
        String strSubstring2 = string.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof r76) {
                    r76 r76Var2 = (r76) obj;
                    if (i3 == 0) {
                        ((ViewGroup.MarginLayoutParams) r76Var2).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) r76Var2).height = 0;
                    }
                    o(r76Var2, strTrim2);
                    return;
                }
                if (obj instanceof h86) {
                    ((h86) obj).z = strTrim2;
                    return;
                } else {
                    if (obj instanceof f86) {
                        ((f86) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f = Float.parseFloat(strTrim2);
                    if (obj instanceof r76) {
                        r76 r76Var3 = (r76) obj;
                        if (i3 == 0) {
                            ((ViewGroup.MarginLayoutParams) r76Var3).width = 0;
                            r76Var3.H = f;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) r76Var3).height = 0;
                            r76Var3.I = f;
                            return;
                        }
                    }
                    if (obj instanceof h86) {
                        h86 h86Var2 = (h86) obj;
                        if (i3 == 0) {
                            h86Var2.c = 0;
                            h86Var2.V = f;
                            return;
                        } else {
                            h86Var2.d = 0;
                            h86Var2.U = f;
                            return;
                        }
                    }
                    if (obj instanceof f86) {
                        f86 f86Var2 = (f86) obj;
                        if (i3 == 0) {
                            f86Var2.b(23, 0);
                            f86Var2.a(39, f);
                            return;
                        } else {
                            f86Var2.b(21, 0);
                            f86Var2.a(40, f);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof r76) {
                        r76 r76Var4 = (r76) obj;
                        if (i3 == 0) {
                            ((ViewGroup.MarginLayoutParams) r76Var4).width = 0;
                            r76Var4.R = fMax;
                            r76Var4.L = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) r76Var4).height = 0;
                            r76Var4.S = fMax;
                            r76Var4.M = 2;
                            return;
                        }
                    }
                    if (obj instanceof h86) {
                        h86 h86Var3 = (h86) obj;
                        if (i3 == 0) {
                            h86Var3.c = 0;
                            h86Var3.e0 = fMax;
                            h86Var3.Y = 2;
                            return;
                        } else {
                            h86Var3.d = 0;
                            h86Var3.f0 = fMax;
                            h86Var3.Z = 2;
                            return;
                        }
                    }
                    if (obj instanceof f86) {
                        f86 f86Var3 = (f86) obj;
                        if (i3 == 0) {
                            f86Var3.b(23, 0);
                            f86Var3.b(54, 2);
                        } else {
                            f86Var3.b(21, 0);
                            f86Var3.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void o(r76 r76Var, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i2 = 0;
            int i3 = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (!strSubstring.equalsIgnoreCase("W")) {
                    i2 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                }
                i3 = i2;
                i2 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i2);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i2, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f = Float.parseFloat(strSubstring3);
                        float f2 = Float.parseFloat(strSubstring4);
                        if (f > 0.0f && f2 > 0.0f) {
                            if (i3 == 1) {
                                Math.abs(f2 / f);
                            } else {
                                Math.abs(f / f2);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        r76Var.G = str;
    }

    public static void p(g86 g86Var, TypedArray typedArray) {
        boolean z;
        int indexCount = typedArray.getIndexCount();
        f86 f86Var = new f86();
        g86Var.h = f86Var;
        i86 i86Var = g86Var.d;
        i86Var.a = false;
        h86 h86Var = g86Var.e;
        h86Var.b = false;
        j86 j86Var = g86Var.c;
        j86Var.a = false;
        k86 k86Var = g86Var.f;
        k86Var.a = false;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArray.getIndex(i2);
            int i3 = j.get(index);
            SparseIntArray sparseIntArray = i;
            switch (i3) {
                case 2:
                    z = false;
                    f86Var.b(2, typedArray.getDimensionPixelSize(index, h86Var.J));
                    continue;
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                case 30:
                case 32:
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                case 61:
                case SyslogConstants.LOG_FTP /* 88 */:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
                case 5:
                    z = false;
                    f86Var.c(5, typedArray.getString(index));
                    continue;
                    break;
                case 6:
                    z = false;
                    f86Var.b(6, typedArray.getDimensionPixelOffset(index, h86Var.D));
                    continue;
                    break;
                case 7:
                    z = false;
                    f86Var.b(7, typedArray.getDimensionPixelOffset(index, h86Var.E));
                    continue;
                    break;
                case 8:
                    z = false;
                    f86Var.b(8, typedArray.getDimensionPixelSize(index, h86Var.K));
                    continue;
                    break;
                case 11:
                    z = false;
                    f86Var.b(11, typedArray.getDimensionPixelSize(index, h86Var.Q));
                    continue;
                    break;
                case 12:
                    z = false;
                    f86Var.b(12, typedArray.getDimensionPixelSize(index, h86Var.R));
                    continue;
                    break;
                case 13:
                    z = false;
                    f86Var.b(13, typedArray.getDimensionPixelSize(index, h86Var.N));
                    continue;
                    break;
                case 14:
                    z = false;
                    f86Var.b(14, typedArray.getDimensionPixelSize(index, h86Var.P));
                    continue;
                    break;
                case 15:
                    z = false;
                    f86Var.b(15, typedArray.getDimensionPixelSize(index, h86Var.S));
                    continue;
                    break;
                case 16:
                    z = false;
                    f86Var.b(16, typedArray.getDimensionPixelSize(index, h86Var.O));
                    continue;
                    break;
                case 17:
                    z = false;
                    f86Var.b(17, typedArray.getDimensionPixelOffset(index, h86Var.e));
                    continue;
                    break;
                case 18:
                    z = false;
                    f86Var.b(18, typedArray.getDimensionPixelOffset(index, h86Var.f));
                    continue;
                    break;
                case 19:
                    z = false;
                    f86Var.a(19, typedArray.getFloat(index, h86Var.g));
                    continue;
                    break;
                case 20:
                    z = false;
                    f86Var.a(20, typedArray.getFloat(index, h86Var.x));
                    continue;
                    break;
                case 21:
                    z = false;
                    f86Var.b(21, typedArray.getLayoutDimension(index, h86Var.d));
                    continue;
                    break;
                case 22:
                    z = false;
                    f86Var.b(22, h[typedArray.getInt(index, j86Var.b)]);
                    continue;
                    break;
                case 23:
                    z = false;
                    f86Var.b(23, typedArray.getLayoutDimension(index, h86Var.c));
                    continue;
                    break;
                case 24:
                    z = false;
                    f86Var.b(24, typedArray.getDimensionPixelSize(index, h86Var.G));
                    continue;
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    z = false;
                    f86Var.b(27, typedArray.getInt(index, h86Var.F));
                    continue;
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    z = false;
                    f86Var.b(28, typedArray.getDimensionPixelSize(index, h86Var.H));
                    continue;
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    z = false;
                    f86Var.b(31, typedArray.getDimensionPixelSize(index, h86Var.L));
                    continue;
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    z = false;
                    f86Var.b(34, typedArray.getDimensionPixelSize(index, h86Var.I));
                    continue;
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    z = false;
                    f86Var.a(37, typedArray.getFloat(index, h86Var.y));
                    continue;
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    z = false;
                    int resourceId = typedArray.getResourceId(index, g86Var.a);
                    g86Var.a = resourceId;
                    f86Var.b(38, resourceId);
                    continue;
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    z = false;
                    f86Var.a(39, typedArray.getFloat(index, h86Var.V));
                    continue;
                    break;
                case 40:
                    z = false;
                    f86Var.a(40, typedArray.getFloat(index, h86Var.U));
                    continue;
                    break;
                case 41:
                    z = false;
                    f86Var.b(41, typedArray.getInt(index, h86Var.W));
                    continue;
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    z = false;
                    f86Var.b(42, typedArray.getInt(index, h86Var.X));
                    continue;
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    z = false;
                    f86Var.a(43, typedArray.getFloat(index, j86Var.d));
                    continue;
                    break;
                case 44:
                    z = false;
                    f86Var.d(44, true);
                    f86Var.a(44, typedArray.getDimension(index, k86Var.n));
                    continue;
                    break;
                case 45:
                    z = false;
                    f86Var.a(45, typedArray.getFloat(index, k86Var.c));
                    continue;
                    break;
                case 46:
                    z = false;
                    f86Var.a(46, typedArray.getFloat(index, k86Var.d));
                    continue;
                    break;
                case 47:
                    z = false;
                    f86Var.a(47, typedArray.getFloat(index, k86Var.e));
                    continue;
                    break;
                case 48:
                    z = false;
                    f86Var.a(48, typedArray.getFloat(index, k86Var.f));
                    continue;
                    break;
                case 49:
                    z = false;
                    f86Var.a(49, typedArray.getDimension(index, k86Var.g));
                    continue;
                    break;
                case 50:
                    z = false;
                    f86Var.a(50, typedArray.getDimension(index, k86Var.h));
                    continue;
                    break;
                case 51:
                    z = false;
                    f86Var.a(51, typedArray.getDimension(index, k86Var.j));
                    continue;
                    break;
                case 52:
                    z = false;
                    f86Var.a(52, typedArray.getDimension(index, k86Var.k));
                    continue;
                    break;
                case 53:
                    z = false;
                    f86Var.a(53, typedArray.getDimension(index, k86Var.l));
                    continue;
                    break;
                case 54:
                    z = false;
                    f86Var.b(54, typedArray.getInt(index, h86Var.Y));
                    continue;
                    break;
                case 55:
                    z = false;
                    f86Var.b(55, typedArray.getInt(index, h86Var.Z));
                    continue;
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    z = false;
                    f86Var.b(56, typedArray.getDimensionPixelSize(index, h86Var.a0));
                    continue;
                    break;
                case 57:
                    z = false;
                    f86Var.b(57, typedArray.getDimensionPixelSize(index, h86Var.b0));
                    continue;
                    break;
                case 58:
                    z = false;
                    f86Var.b(58, typedArray.getDimensionPixelSize(index, h86Var.c0));
                    continue;
                    break;
                case 59:
                    z = false;
                    f86Var.b(59, typedArray.getDimensionPixelSize(index, h86Var.d0));
                    continue;
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    z = false;
                    f86Var.a(60, typedArray.getFloat(index, k86Var.b));
                    continue;
                    break;
                case 62:
                    z = false;
                    f86Var.b(62, typedArray.getDimensionPixelSize(index, h86Var.B));
                    continue;
                    break;
                case 63:
                    z = false;
                    f86Var.a(63, typedArray.getFloat(index, h86Var.C));
                    continue;
                    break;
                case 64:
                    z = false;
                    f86Var.b(64, m(typedArray, index, i86Var.b));
                    continue;
                    break;
                case 65:
                    z = false;
                    if (typedArray.peekValue(index).type == 3) {
                        f86Var.c(65, typedArray.getString(index));
                        continue;
                    } else {
                        f86Var.c(65, tx9.e[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    z = false;
                    f86Var.b(66, typedArray.getInt(index, 0));
                    continue;
                    break;
                case 67:
                    f86Var.a(67, typedArray.getFloat(index, i86Var.h));
                    break;
                case 68:
                    f86Var.a(68, typedArray.getFloat(index, j86Var.e));
                    break;
                case 69:
                    f86Var.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                    f86Var.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case SyslogConstants.LOG_CRON /* 72 */:
                    f86Var.b(72, typedArray.getInt(index, h86Var.g0));
                    break;
                case 73:
                    f86Var.b(73, typedArray.getDimensionPixelSize(index, h86Var.h0));
                    break;
                case 74:
                    f86Var.c(74, typedArray.getString(index));
                    break;
                case 75:
                    f86Var.d(75, typedArray.getBoolean(index, h86Var.o0));
                    break;
                case 76:
                    f86Var.b(76, typedArray.getInt(index, i86Var.e));
                    break;
                case 77:
                    f86Var.c(77, typedArray.getString(index));
                    break;
                case 78:
                    f86Var.b(78, typedArray.getInt(index, j86Var.c));
                    break;
                case 79:
                    f86Var.a(79, typedArray.getFloat(index, i86Var.g));
                    break;
                case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                    f86Var.d(80, typedArray.getBoolean(index, h86Var.m0));
                    break;
                case 81:
                    f86Var.d(81, typedArray.getBoolean(index, h86Var.n0));
                    break;
                case 82:
                    f86Var.b(82, typedArray.getInteger(index, i86Var.c));
                    break;
                case 83:
                    f86Var.b(83, m(typedArray, index, k86Var.i));
                    break;
                case 84:
                    f86Var.b(84, typedArray.getInteger(index, i86Var.j));
                    break;
                case 85:
                    f86Var.a(85, typedArray.getFloat(index, i86Var.i));
                    break;
                case 86:
                    int i4 = typedArray.peekValue(index).type;
                    if (i4 == 1) {
                        int resourceId2 = typedArray.getResourceId(index, -1);
                        i86Var.m = resourceId2;
                        f86Var.b(89, resourceId2);
                        if (i86Var.m != -1) {
                            i86Var.l = -2;
                            f86Var.b(88, -2);
                        }
                    } else if (i4 == 3) {
                        String string = typedArray.getString(index);
                        i86Var.k = string;
                        f86Var.c(90, string);
                        if (i86Var.k.indexOf("/") > 0) {
                            int resourceId3 = typedArray.getResourceId(index, -1);
                            i86Var.m = resourceId3;
                            f86Var.b(89, resourceId3);
                            i86Var.l = -2;
                            f86Var.b(88, -2);
                        } else {
                            i86Var.l = -1;
                            f86Var.b(88, -1);
                        }
                    } else {
                        int integer = typedArray.getInteger(index, i86Var.m);
                        i86Var.l = integer;
                        f86Var.b(88, integer);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
                case 93:
                    f86Var.b(93, typedArray.getDimensionPixelSize(index, h86Var.M));
                    break;
                case 94:
                    f86Var.b(94, typedArray.getDimensionPixelSize(index, h86Var.T));
                    break;
                case 95:
                    n(f86Var, typedArray, index, 0);
                    z = false;
                    continue;
                    break;
                case SyslogConstants.LOG_NTP /* 96 */:
                    n(f86Var, typedArray, index, 1);
                    break;
                case 97:
                    f86Var.b(97, typedArray.getInt(index, h86Var.p0));
                    break;
                case 98:
                    if (MotionLayout.V1) {
                        int resourceId4 = typedArray.getResourceId(index, g86Var.a);
                        g86Var.a = resourceId4;
                        if (resourceId4 == -1) {
                            g86Var.b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        g86Var.b = typedArray.getString(index);
                    } else {
                        g86Var.a = typedArray.getResourceId(index, g86Var.a);
                    }
                    break;
                case LogPriority.NONE /* 99 */:
                    f86Var.d(99, typedArray.getBoolean(index, h86Var.h));
                    break;
            }
            z = false;
        }
    }

    public final void a(MotionLayout motionLayout) {
        g86 g86Var;
        int childCount = motionLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = motionLayout.getChildAt(i2);
            int id = childAt.getId();
            Integer numValueOf = Integer.valueOf(id);
            HashMap map = this.g;
            if (!map.containsKey(numValueOf)) {
                Log.w("ConstraintSet", "id unknown " + cvt.z(childAt));
            } else if (this.f && id == -1) {
                k530.m("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            } else if (map.containsKey(Integer.valueOf(id)) && (g86Var = (g86) map.get(Integer.valueOf(id))) != null) {
                l76.f(childAt, g86Var.g);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        c(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public final void c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap map = this.g;
        HashSet<Integer> hashSet = new HashSet(map.keySet());
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + cvt.z(childAt));
            } else {
                if (this.f && id == -1) {
                    k530.m("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (id != -1) {
                    if (map.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        g86 g86Var = (g86) map.get(Integer.valueOf(id));
                        if (g86Var != null) {
                            j86 j86Var = g86Var.c;
                            h86 h86Var = g86Var.e;
                            k86 k86Var = g86Var.f;
                            if (childAt instanceof Barrier) {
                                h86Var.i0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(h86Var.g0);
                                barrier.setMargin(h86Var.h0);
                                barrier.setAllowsGoneWidget(h86Var.o0);
                                int[] iArr = h86Var.j0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = h86Var.k0;
                                    if (str != null) {
                                        int[] iArrG = g(barrier, str);
                                        h86Var.j0 = iArrG;
                                        barrier.setReferencedIds(iArrG);
                                    }
                                }
                            }
                            r76 r76Var = (r76) childAt.getLayoutParams();
                            r76Var.a();
                            g86Var.b(r76Var);
                            l76.f(childAt, g86Var.g);
                            childAt.setLayoutParams(r76Var);
                            if (j86Var.c == 0) {
                                childAt.setVisibility(j86Var.b);
                            }
                            childAt.setAlpha(j86Var.d);
                            childAt.setRotation(k86Var.b);
                            childAt.setRotationX(k86Var.c);
                            childAt.setRotationY(k86Var.d);
                            childAt.setScaleX(k86Var.e);
                            childAt.setScaleY(k86Var.f);
                            if (k86Var.i != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(k86Var.i);
                                if (viewFindViewById != null) {
                                    float bottom = (viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f;
                                    float right = (viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left = right - childAt.getLeft();
                                        float top = bottom - childAt.getTop();
                                        childAt.setPivotX(left);
                                        childAt.setPivotY(top);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(k86Var.g)) {
                                    childAt.setPivotX(k86Var.g);
                                }
                                if (!Float.isNaN(k86Var.h)) {
                                    childAt.setPivotY(k86Var.h);
                                }
                            }
                            childAt.setTranslationX(k86Var.j);
                            childAt.setTranslationY(k86Var.k);
                            childAt.setTranslationZ(k86Var.l);
                            if (k86Var.m) {
                                childAt.setElevation(k86Var.n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            g86 g86Var2 = (g86) map.get(num);
            if (g86Var2 != null) {
                h86 h86Var2 = g86Var2.e;
                if (h86Var2.i0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = h86Var2.j0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = h86Var2.k0;
                        if (str2 != null) {
                            int[] iArrG2 = g(barrier2, str2);
                            h86Var2.j0 = iArrG2;
                            barrier2.setReferencedIds(iArrG2);
                        }
                    }
                    barrier2.setType(h86Var2.g0);
                    barrier2.setMargin(h86Var2.h0);
                    g5w g5wVar = ConstraintLayout.q;
                    r76 r76Var2 = new r76();
                    barrier2.l();
                    g86Var2.b(r76Var2);
                    constraintLayout.addView(barrier2, r76Var2);
                }
                if (h86Var2.a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    g5w g5wVar2 = ConstraintLayout.q;
                    r76 r76Var3 = new r76();
                    g86Var2.b(r76Var3);
                    constraintLayout.addView(guideline, r76Var3);
                }
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = constraintLayout.getChildAt(i3);
            if (childAt2 instanceof o76) {
                ((o76) childAt2).e(constraintLayout);
            }
        }
    }

    public final void e(int i2, Context context) {
        f((ConstraintLayout) LayoutInflater.from(context).inflate(i2, (ViewGroup) null));
    }

    public final void f(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap map = this.g;
        map.clear();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            r76 r76Var = (r76) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f && id == -1) {
                k530.m("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new g86());
            }
            g86 g86Var = (g86) map.get(Integer.valueOf(id));
            if (g86Var != null) {
                j86 j86Var = g86Var.c;
                h86 h86Var = g86Var.e;
                k86 k86Var = g86Var.f;
                g86Var.g = l76.a(childAt, this.e);
                g86.a(g86Var, id, r76Var);
                j86Var.b = childAt.getVisibility();
                j86Var.d = childAt.getAlpha();
                k86Var.b = childAt.getRotation();
                k86Var.c = childAt.getRotationX();
                k86Var.d = childAt.getRotationY();
                k86Var.e = childAt.getScaleX();
                k86Var.f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    k86Var.g = pivotX;
                    k86Var.h = pivotY;
                }
                k86Var.j = childAt.getTranslationX();
                k86Var.k = childAt.getTranslationY();
                k86Var.l = childAt.getTranslationZ();
                if (k86Var.m) {
                    k86Var.n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    h86Var.o0 = barrier.getAllowsGoneWidget();
                    h86Var.j0 = barrier.getReferencedIds();
                    h86Var.g0 = barrier.getType();
                    h86Var.h0 = barrier.getMargin();
                }
            }
        }
    }

    public final g86 i(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.g;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i2), new g86());
        }
        return (g86) map.get(Integer.valueOf(i2));
    }

    public final g86 j(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.g;
        if (map.containsKey(numValueOf)) {
            return (g86) map.get(Integer.valueOf(i2));
        }
        return null;
    }

    public final void k(int i2, Context context) {
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    g86 g86VarH = h(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        g86VarH.e.a = true;
                    }
                    this.g.put(Integer.valueOf(g86VarH.a), g86VarH);
                }
            }
        } catch (IOException e) {
            Log.e("ConstraintSet", "Error parsing resource: " + i2, e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintSet", "Error parsing resource: " + i2, e2);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void l(Context context, XmlResourceParser xmlResourceParser) {
        try {
            int eventType = xmlResourceParser.getEventType();
            g86 g86VarH = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case -2025855158:
                            if (!name.equals("Layout")) {
                                continue;
                            } else {
                                if (g86VarH == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                g86VarH.e.b(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (g86VarH == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                g86VarH.d.b(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                continue;
                            } else {
                                g86VarH = h(context, Xml.asAttributeSet(xmlResourceParser), true);
                            }
                            break;
                        case -1269513683:
                            if (!name.equals("PropertySet")) {
                                continue;
                            } else {
                                if (g86VarH == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                g86VarH.c.b(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (g86VarH == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                g86VarH.f.b(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                g86VarH = h(context, Xml.asAttributeSet(xmlResourceParser), false);
                                h86 h86Var = g86VarH.e;
                                h86Var.a = true;
                                h86Var.b = true;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                continue;
                            }
                            break;
                        case 1331510167:
                            if (!name.equals("Barrier")) {
                                continue;
                            } else {
                                g86VarH = h(context, Xml.asAttributeSet(xmlResourceParser), false);
                                g86VarH.e.i0 = 1;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                continue;
                            }
                            break;
                        case 1803088381:
                            if (!name.equals("Constraint")) {
                                continue;
                            } else {
                                g86VarH = h(context, Xml.asAttributeSet(xmlResourceParser), false);
                            }
                            break;
                        default:
                            continue;
                    }
                    if (g86VarH == null) {
                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                    }
                    l76.e(context, xmlResourceParser, g86VarH.g);
                } else if (eventType == 3) {
                    String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (!lowerCase.equals("guideline")) {
                                break;
                            }
                            break;
                        case -190376483:
                            if (!lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (!lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (!lowerCase.equals("constraintset")) {
                                continue;
                            } else {
                                return;
                            }
                            break;
                        default:
                            continue;
                    }
                    this.g.put(Integer.valueOf(g86VarH.a), g86VarH);
                    g86VarH = null;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e) {
            Log.e("ConstraintSet", "Error parsing XML resource", e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintSet", "Error parsing XML resource", e2);
        }
    }
}
