package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tm6 extends lwx implements Function2 {
    public final /* synthetic */ Uri h;
    public final /* synthetic */ ko40 i;
    public final /* synthetic */ String j;
    public final /* synthetic */ jwc k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm6(Uri uri, ko40 ko40Var, String str, jwc jwcVar, Continuation continuation) {
        super(2, continuation);
        this.h = uri;
        this.i = ko40Var;
        this.j = str;
        this.k = jwcVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new tm6(this.h, this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((tm6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Exception {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        String path = this.h.getPath();
        if (path == null) {
            k530.f("No cache path created.");
            return null;
        }
        ko40 ko40Var = this.i;
        File fileA = ((ft3) ko40Var.d).a(path);
        int i = Build.VERSION.SDK_INT;
        String str = this.j;
        if (i < 29) {
            File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            if (!externalStoragePublicDirectory.exists()) {
                externalStoragePublicDirectory.mkdirs();
            }
            File file = new File(externalStoragePublicDirectory, str);
            FileInputStream fileInputStream = new FileInputStream(fileA);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    long jU = jq6.u(fileInputStream, fileOutputStream);
                    fileOutputStream.close();
                    Long l = new Long(jU);
                    fileInputStream.close();
                    return l;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    vbh.o(fileInputStream, th3);
                    throw th4;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "image/" + this.k.getType());
        contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS);
        contentValues.put("is_pending", new Integer(1));
        ContentResolver contentResolver = ((Context) ko40Var.c).getContentResolver();
        Uri uriInsert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            k530.f("Failed to create MediaStore entry");
            return null;
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(fileA));
            try {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                try {
                    if (outputStreamOpenOutputStream == null) {
                        throw new IllegalStateException("Failed to open output stream");
                    }
                    jq6.u(bufferedInputStream, outputStreamOpenOutputStream);
                    outputStreamOpenOutputStream.close();
                    bufferedInputStream.close();
                    contentValues.clear();
                    contentValues.put("is_pending", new Integer(0));
                    return new Integer(contentResolver.update(uriInsert, contentValues, null, null));
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        vbh.o(outputStreamOpenOutputStream, th5);
                        throw th6;
                    }
                }
            } catch (Throwable th7) {
                try {
                    throw th7;
                } catch (Throwable th8) {
                    vbh.o(bufferedInputStream, th7);
                    throw th8;
                }
            }
        } catch (Exception e) {
            contentResolver.delete(uriInsert, null, null);
            throw e;
        }
    }
}
