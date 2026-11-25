package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import java.io.File;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wiv {
    public static final String h = StringsKt.Y("/", "/logs");
    public final Context a;
    public final noe b;
    public final sb60 c;
    public final ofy d;
    public final to6 e;
    public final io6 f;
    public final io6 g;

    public wiv(Context context, noe noeVar, sb60 sb60Var, ofy ofyVar, to6 to6Var, io6 io6Var, io6 io6Var2) {
        noeVar.getClass();
        ofyVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        io6Var2.getClass();
        this.a = context;
        this.b = noeVar;
        this.c = sb60Var;
        this.d = ofyVar;
        this.e = to6Var;
        this.f = io6Var;
        this.g = io6Var2;
    }

    public final Intent a(Uri uri) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("application/zip");
        Context context = this.a;
        intent.putExtra("android.intent.extra.EMAIL", new String[]{context.getResources().getString(R.string.email_address_contact)});
        intent.putExtra("android.intent.extra.SUBJECT", context.getResources().getString(R.string.email_subject_contact, this.b.b()));
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.addFlags(1);
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0090 A[Catch: all -> 0x009f, TRY_LEAVE, TryCatch #3 {all -> 0x009f, blocks: (B:23:0x008c, B:25:0x0090, B:33:0x00b4, B:37:0x00c9, B:36:0x00bc, B:32:0x00ac, B:29:0x00a2), top: B:51:0x008c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc A[Catch: all -> 0x009f, TryCatch #3 {all -> 0x009f, blocks: (B:23:0x008c, B:25:0x0090, B:33:0x00b4, B:37:0x00c9, B:36:0x00bc, B:32:0x00ac, B:29:0x00a2), top: B:51:0x008c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Comparable b(laz lazVar, yk6 yk6Var) throws Throwable {
        viv vivVar;
        lvw lvwVar;
        Throwable th;
        String str;
        Object obj;
        lvw lvwVar2;
        File file;
        Object fctVar;
        Throwable thB;
        if (yk6Var instanceof viv) {
            vivVar = (viv) yk6Var;
            int i = vivVar.n;
            if ((i & Level.ALL_INT) != 0) {
                vivVar.n = i - Level.ALL_INT;
            } else {
                vivVar = new viv(this, yk6Var);
            }
        } else {
            vivVar = new viv(this, yk6Var);
        }
        Object obj2 = vivVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vivVar.n;
        Context context = this.a;
        Object obj3 = null;
        Uri uri = null;
        if (i2 == 0) {
            hzg.W(obj2);
            ofy ofyVar = lazVar.a;
            eaz eazVar = lazVar.b;
            ruw ruwVar = new ruw("buildShareableArchive", lazVar.c);
            lvwVar = new lvw(ofyVar, eazVar, ruwVar);
            phd.r("buildShareableArchive", lazVar.a.o(), eazVar, ruwVar);
            try {
                sb60 sb60Var = this.c;
                File file2 = new File(context.getFilesDir(), h);
                file2.mkdirs();
                vivVar.h = lazVar;
                vivVar.i = "buildShareableArchive";
                vivVar.j = lvwVar;
                vivVar.k = lvwVar;
                vivVar.n = 1;
                Object objK0 = ln1.K0((io6) sb60Var.h, new idj(lvwVar, file2, sb60Var, null), vivVar);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
                obj = objK0;
                lvwVar2 = lvwVar;
                str = "buildShareableArchive";
                file = (File) obj;
                if (file == null) {
                    tfj.k(lvwVar2.d, "SendAtzipFile", "Failed to build .atzip log export", null, null, null, 24);
                } else {
                    ect ectVar = gct.c;
                    fctVar = FileProvider.c(context, "com.qazaqtour.qazaqtour.provider", file);
                    thB = gct.b(fctVar);
                    if (thB == null) {
                        obj3 = fctVar;
                    } else {
                        tfj.k(lvwVar2.d, "SendAtzipFile", ".atzip is outside the FileProvider paths", thB, null, null, 24);
                    }
                    uri = (Uri) obj3;
                }
                phd.l(str, str, lazVar.a.o(), lazVar.b, lvwVar.c);
                return uri;
            } catch (Throwable th2) {
                th = th2;
                str = "buildShareableArchive";
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvwVar2 = vivVar.k;
            lvw lvwVar3 = vivVar.j;
            str = vivVar.i;
            laz lazVar2 = vivVar.h;
            try {
                hzg.W(obj2);
                obj = obj2;
                lvwVar = lvwVar3;
                lazVar = lazVar2;
                try {
                    file = (File) obj;
                    if (file == null) {
                        tfj.k(lvwVar2.d, "SendAtzipFile", "Failed to build .atzip log export", null, null, null, 24);
                    } else {
                        try {
                            ect ectVar2 = gct.c;
                            fctVar = FileProvider.c(context, "com.qazaqtour.qazaqtour.provider", file);
                        } catch (Throwable th3) {
                            ect ectVar3 = gct.c;
                            fctVar = new fct(th3);
                        }
                        thB = gct.b(fctVar);
                        if (thB == null) {
                            obj3 = fctVar;
                        } else {
                            tfj.k(lvwVar2.d, "SendAtzipFile", ".atzip is outside the FileProvider paths", thB, null, null, 24);
                        }
                        uri = (Uri) obj3;
                    }
                    phd.l(str, str, lazVar.a.o(), lazVar.b, lvwVar.c);
                    return uri;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                lvwVar = lvwVar3;
                lazVar = lazVar2;
            }
        }
        phd.l(str, str, lazVar.a.o(), lazVar.b, lvwVar.c);
        throw th;
    }
}
