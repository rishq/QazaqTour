package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Environment;
import com.alltrails.alltrails.R;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.time.DateTimeException;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lsj {
    public final s9 a;

    public lsj(s9 s9Var) {
        s9Var.getClass();
        this.a = s9Var;
    }

    public static File b(long j, Context context) {
        return new File(new File(String.valueOf(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)).concat("/static_map_images")), d6e.j(j, "static-map-", ".png"));
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:80:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:82:0x0202  */
    /* JADX WARN: Code duplicated, block: B:84:0x020f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0211  */
    /* JADX WARN: Code duplicated, block: B:89:0x022c  */
    public final ksj a(b40 b40Var, Context context, boolean z, lvp lvpVar, boolean z2) {
        String str;
        b40 b40Var2;
        String str2;
        String strB0;
        String str3;
        String strJ;
        String strC;
        String str4;
        ArrayList arrayList;
        String strE;
        cc10 cc10Var;
        String lastName;
        ws10 ws10Var = this.a.a.k;
        ws10Var.getClass();
        wq10 user = b40Var.getUser();
        boolean zR = ws10Var.r(user != null ? user.getRemoteId() : -1L);
        wq10 user2 = b40Var.getUser();
        String string = (zR || user2 == null) ? null : context.getResources().getString(R.string.user_name_first_last, user2.getFirstName(), user2.getLastName());
        long remoteId = b40Var.getRemoteId();
        ri1.a.getClass();
        String strA = ri1.a(context);
        beg begVar = beg.c;
        List listC = a.c(new jsj(null, ml6.C(remoteId, strA, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), 0)));
        long remoteId2 = b40Var.getRemoteId();
        jsj jsjVar = new jsj(b(remoteId2, context), obq.f(context, Long.valueOf(remoteId2)));
        long remoteId3 = b40Var.getRemoteId();
        jsj jsjVar2 = new jsj(b(remoteId3, context), new oeg(ri1.a(context), d6e.j(remoteId3, "v4/maps/", "/static_map"), new ydg(250, 250), udg.b, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), false, null, false, false, null, null, null, null, null, null, 65504).p);
        wq10 user3 = b40Var.getUser();
        String firstName = user3 != null ? user3.getFirstName() : null;
        wq10 user4 = b40Var.getUser();
        Character chValueOf = (user4 == null || (lastName = user4.getLastName()) == null) ? null : Character.valueOf(sdx.G(lastName));
        apy apyVar = (firstName == null || chValueOf == null) ? null : new apy(firstName + ServerSentEventKt.SPACE + chValueOf.charValue() + ".");
        Integer num = (Integer) yg8.i0(lvpVar);
        boolean z3 = (num != null ? num.intValue() : 0) > 0;
        yrj yrjVar = new yrj(b40Var.getRemoteId(), b40Var.getLocalId());
        String updatedAt = b40Var.getMetadata().getUpdatedAt();
        String presentationType = b40Var.getPresentationType();
        String str5 = presentationType == null ? "" : presentationType;
        try {
            String createdAt = b40Var.getMetadata().getCreatedAt();
            str = createdAt != null ? DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).format(ZonedDateTime.parse(mri.L(createdAt, b40Var.getMetadata().getTimezone()).toString())) : null;
        } catch (DateTimeParseException e) {
            y.d(e);
        } catch (DateTimeException e2) {
            y.d(e2);
        }
        String string2 = str != null ? context.getString(R.string.map_name, str) : null;
        String name = b40Var.getName();
        if (name != null) {
            string2 = name;
        } else if (string2 == null) {
            string2 = "";
        }
        String strR = x2j.R(b40Var, context);
        if (b40Var.hasRoutesOrTracks()) {
            b40Var2 = b40Var;
            pbk pbkVarC = cv5.c(b40Var2, null);
            ggg gggVar = ggg.a;
            q3l q3lVar = q3l.a;
            if (pbkVarC != null) {
                cc10 cc10Var2 = z ? q3lVar : gggVar;
                Resources resources = context.getResources();
                resources.getClass();
                str2 = updatedAt;
                str3 = "";
                strJ = cc10Var2.j(resources, pbkVarC.a);
                if (strJ == null) {
                }
                if (pbkVarC != null) {
                    double d = pbkVarC.b;
                    if (z) {
                        cc10Var = q3lVar;
                    } else {
                        cc10Var = gggVar;
                    }
                    Resources resources2 = context.getResources();
                    resources2.getClass();
                    strC = cc10Var.c(resources2, d);
                } else {
                    strC = null;
                }
                if (strC == null) {
                    strC = str3;
                }
                if (pbkVarC != null) {
                    long j = pbkVarC.d;
                    Resources resources3 = context.getResources();
                    resources3.getClass();
                    strE = a930.E(j, resources3);
                    if (strE == null) {
                        str4 = str3;
                    } else {
                        if (!StringsKt.T(strE)) {
                            strE = context.getString(R.string.content_card_estimate, strE);
                        }
                        if (strE != null) {
                            str4 = strE;
                        } else {
                            str4 = str3;
                        }
                    }
                } else {
                    str4 = str3;
                }
                List listJ = iz4.j(strJ, strC, str4);
                arrayList = new ArrayList();
                for (Object obj : listJ) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                String string3 = context.getResources().getString(R.string.list_item_separator_one_space);
                string3.getClass();
                strB0 = CollectionsKt.b0(arrayList, string3, null, null, null, 62);
            } else {
                str2 = updatedAt;
                str3 = "";
            }
            strJ = str3;
            if (pbkVarC != null) {
                double d2 = pbkVarC.b;
                if (z) {
                    cc10Var = q3lVar;
                } else {
                    cc10Var = gggVar;
                }
                Resources resources4 = context.getResources();
                resources4.getClass();
                strC = cc10Var.c(resources4, d2);
            } else {
                strC = null;
            }
            if (strC == null) {
                strC = str3;
            }
            if (pbkVarC != null) {
                long j2 = pbkVarC.d;
                Resources resources5 = context.getResources();
                resources5.getClass();
                strE = a930.E(j2, resources5);
                if (strE == null) {
                    str4 = str3;
                } else {
                    if (!StringsKt.T(strE)) {
                        strE = context.getString(R.string.content_card_estimate, strE);
                    }
                    if (strE != null) {
                        str4 = strE;
                    } else {
                        str4 = str3;
                    }
                }
            } else {
                str4 = str3;
            }
            List listJ2 = iz4.j(strJ, strC, str4);
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            String string4 = context.getResources().getString(R.string.list_item_separator_one_space);
            string4.getClass();
            strB0 = CollectionsKt.b0(arrayList, string4, null, null, null, 62);
        } else {
            b40Var2 = b40Var;
            string2 = string2;
            str2 = updatedAt;
            strB0 = null;
        }
        return new ksj(yrjVar, str2, str5, string2, strR, strB0, string, listC, jsjVar, jsjVar2, 0, 0, z3, 8, 8, Intrinsics.f(b40Var2.getPresentationType(), "track"), lvpVar, zR, doy.c(!z2 && (zR || apyVar != null)), apyVar);
    }
}
