package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.camera2.CameraCharacteristics;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.core.content.FileProvider;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import io.ktor.http.LinkHeader;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w7 {
    public static void a(UserDetailsFragment userDetailsFragment, eu10 eu10Var) {
        Uri uriC;
        Context context = userDetailsFragment.getContext();
        if (context == null) {
            return;
        }
        Intent intentCreateChooser = null;
        try {
            File fileE = e(context, "atphoto_camera_tempfile", null);
            uriC = fileE == null ? null : FileProvider.c(context, "com.qazaqtour.qazaqtour.provider", fileE);
        } catch (IOException e) {
            y.b("CameraUtil", "Error creating file on external storage", e);
        }
        if (uriC == null) {
            gow.n(userDetailsFragment.requireView(), R.string.message_photo_upload_file_creation_failed, 0).k();
            return;
        }
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uriC);
        intent.addFlags(1);
        intent.addFlags(2);
        List<ResolveInfo> listQueryIntentActivities = Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(65536L)) : context.getPackageManager().queryIntentActivities(intent, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        listQueryIntentActivities.getClass();
        Iterator<T> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            context.grantUriPermission(((ResolveInfo) it.next()).activityInfo.packageName, uriC, 3);
        }
        if (intent.resolveActivity(context.getPackageManager()) == null) {
            y.a("getCameraIntent", "No activity found to handle taking a picture");
        } else {
            List<ResolveInfo> listQueryIntentActivities2 = Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(64L)) : context.getPackageManager().queryIntentActivities(intent, 64);
            listQueryIntentActivities2.getClass();
            intentCreateChooser = listQueryIntentActivities2.size() > 1 ? Intent.createChooser(intent, context.getString(R.string.take_photo)) : intent;
        }
        if (intentCreateChooser == null) {
            return;
        }
        eu10Var.invoke(uriC, intentCreateChooser);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0091 A[Catch: IOException -> 0x0094, TRY_LEAVE, TryCatch #6 {IOException -> 0x0094, blocks: (B:43:0x008c, B:45:0x0091), top: B:57:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:57:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final File b(String str, Uri uri, Context context, String str2) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream = null;
        if (uri == null || context == null) {
            y.h("CameraUtil", "cannot create file -- uri and context are required");
            return null;
        }
        try {
            if (!o2o.B()) {
                y.h("CameraUtil", "cannot create file -- external storage not available");
                return null;
            }
            try {
                try {
                    str = File.createTempFile(((String) str) + "_" + System.currentTimeMillis(), ".jpg", i(context, str2));
                    try {
                        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(context.getContentResolver().openInputStream(uri));
                        try {
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream((File) str));
                            try {
                                byte[] bArr = new byte[1024];
                                bufferedInputStream2.read(bArr);
                                do {
                                    bufferedOutputStream.write(bArr);
                                } while (bufferedInputStream2.read(bArr) != -1);
                                bufferedInputStream2.close();
                            } catch (IOException e) {
                                e = e;
                                bufferedInputStream = bufferedInputStream2;
                                str = str;
                                try {
                                    y.b("CameraUtil", "Error copying file", e);
                                    if (bufferedInputStream != null) {
                                        bufferedInputStream.close();
                                    }
                                    if (bufferedOutputStream != null) {
                                    }
                                    return str;
                                } catch (Throwable th) {
                                    th = th;
                                    if (bufferedInputStream != null) {
                                        try {
                                            bufferedInputStream.close();
                                            if (bufferedOutputStream != null) {
                                                bufferedOutputStream.close();
                                            }
                                        } catch (IOException unused) {
                                            throw th;
                                        }
                                    } else if (bufferedOutputStream != null) {
                                        bufferedOutputStream.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedInputStream = bufferedInputStream2;
                                if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                    if (bufferedOutputStream != null) {
                                        bufferedOutputStream.close();
                                    }
                                } else if (bufferedOutputStream != null) {
                                    bufferedOutputStream.close();
                                }
                                throw th;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            bufferedOutputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedOutputStream = null;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        bufferedOutputStream = null;
                        str = str;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedOutputStream = null;
                }
            } catch (IOException e4) {
                e = e4;
                str = 0;
                bufferedOutputStream = null;
            }
            bufferedOutputStream.close();
        } catch (IOException unused2) {
        }
        return str;
    }

    public static final File c(String str, Uri uri, q qVar) {
        return b(str, uri, qVar, null);
    }

    public static final void d(Context context, File file) {
        context.getClass();
        hvp hvpVar = new hvp("CameraUtil", "copyPhotoToMediaStore");
        hvpVar.e("File: " + file);
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("mime_type", "image/jpeg");
            contentValues.put(LinkHeader.Parameters.Title, byc.j(file));
            contentValues.put("date_added", Long.valueOf(file.lastModified() / 1000));
            if (Build.VERSION.SDK_INT >= 29) {
                contentValues.put("datetaken", Long.valueOf(file.lastModified()));
                contentValues.put("relative_path", context.getString(R.string.media_store_path));
            }
            ContentResolver contentResolver = context.getContentResolver();
            Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            hvpVar.e("Image Uri:" + uriInsert);
            if (uriInsert == null) {
                y.b("CameraUtil", "No Content URI provided", new RuntimeException("No Content URI provided"));
                return;
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                try {
                    hvpVar.e("Copied Image data:" + a930.x(bufferedInputStream, outputStreamOpenOutputStream));
                    Unit unit = Unit.a;
                    vbh.o(outputStreamOpenOutputStream, null);
                    bufferedInputStream.close();
                    hvpVar.b("");
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(outputStreamOpenOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    vbh.o(bufferedInputStream, th3);
                    throw th4;
                }
            }
        } catch (Exception e) {
            y.b("CameraUtil", "Error uploading image to mediastore", e);
        }
    }

    public static final File e(Context context, String str, String str2) {
        context.getClass();
        if (!o2o.B()) {
            y.h("CameraUtil", "cannot create image file -- external storage not available");
            return null;
        }
        return File.createTempFile(str + "_" + System.currentTimeMillis(), ".jpg", i(context, str2));
    }

    public static final File f(String str, q qVar) {
        qVar.getClass();
        return e(qVar, str, null);
    }

    public static final double g(double d, double d2, double d3) {
        return Build.VERSION.SDK_INT >= 33 ? Math.fma(d, d2, d3) : new BigDecimal(d).multiply(new BigDecimal(d2)).add(new BigDecimal(d3)).doubleValue();
    }

    public static g3e h(Intent intent) {
        f3e f3eVar = null;
        if (Build.VERSION.SDK_INT < 33) {
            Serializable serializableExtra = intent != null ? intent.getSerializableExtra("FullscreenDestinationKey") : null;
            if (serializableExtra instanceof f3e) {
                f3eVar = (f3e) serializableExtra;
            }
        } else if (intent != null) {
            f3eVar = (f3e) intent.getSerializableExtra("FullscreenDestinationKey", f3e.class);
        }
        return new g3e(f3eVar);
    }

    public static File i(Context context, String str) {
        context.getClass();
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (externalFilesDir == null) {
            externalFilesDir = null;
        } else if (str != null) {
            externalFilesDir = new File(externalFilesDir, str);
        }
        if (externalFilesDir != null && !externalFilesDir.exists() && !externalFilesDir.mkdirs()) {
            y.c("CameraUtil", "Cannot create album storage dir", true);
        }
        return externalFilesDir;
    }

    public static tc2 j(AudioManager audioManager, pc2 pc2Var, sfg sfgVar, List list) {
        List<AudioProfile> directProfilesForAttributes = audioManager.getDirectProfilesForAttributes(pc2Var.a());
        HashMap map = new HashMap();
        map.put(2, new HashSet(j62.A(12)));
        for (int i = 0; i < directProfilesForAttributes.size(); i++) {
            AudioProfile audioProfile = directProfilesForAttributes.get(i);
            if (audioProfile.getEncapsulationType() != 1) {
                int format = audioProfile.getFormat();
                if (va20.M(format) || tc2.h.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        Set set = (Set) map.get(Integer.valueOf(format));
                        set.getClass();
                        set.addAll(j62.A(audioProfile.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(j62.A(audioProfile.getChannelMasks())));
                    }
                }
            }
        }
        nfg nfgVarS = sfg.s();
        for (Map.Entry entry : map.entrySet()) {
            nfgVarS.b(new sc2((Set) entry.getValue(), ((Integer) entry.getKey()).intValue()));
        }
        return new tc2(nfgVarS.g(), sfgVar, list);
    }

    public static AudioDeviceInfo k(AudioManager audioManager, pc2 pc2Var) {
        audioManager.getClass();
        List audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes(pc2Var.a());
        if (audioDevicesForAttributes.isEmpty()) {
            return null;
        }
        return (AudioDeviceInfo) audioDevicesForAttributes.get(0);
    }

    public static final Parcelable l(Bundle bundle, String str, Class cls) {
        bundle.getClass();
        return Build.VERSION.SDK_INT >= 33 ? (Parcelable) bundle.getParcelable(str, cls) : bundle.getParcelable(str);
    }

    public static Object m(Intent intent) {
        return intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT", ComponentName.class);
    }

    public static final Parcelable n(Intent intent, String str, Class cls) {
        intent.getClass();
        return Build.VERSION.SDK_INT >= 33 ? (Parcelable) intent.getParcelableExtra(str, cls) : intent.getParcelableExtra(str);
    }

    public static cx9 o(g24 g24Var) {
        Long l = (Long) g24Var.a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
        if (l != null) {
            return (cx9) ex9.a.get(l);
        }
        return null;
    }

    public static final Serializable p(Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 33) {
            return bundle.getSerializable("extra:requestToken", hfn.class);
        }
        Serializable serializable = bundle.getSerializable("extra:requestToken");
        if (serializable != null) {
            return serializable;
        }
        return null;
    }

    public static final Serializable q(Intent intent, String str, Class cls) {
        intent.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            return intent.getSerializableExtra(str, cls);
        }
        Serializable serializableExtra = intent.getSerializableExtra(str);
        if (serializableExtra != null) {
            return serializableExtra;
        }
        return null;
    }

    public static String r(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static /* synthetic */ void s(Context context) {
        PackageInfo packageInfo = Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L)) : context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        igu.c = packageInfo.packageName;
        String str = packageInfo.versionName;
        if (str == null) {
            str = "unknown";
        }
        igu.d = str;
    }

    public static boolean t(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static final void u(bwq bwqVar, Object obj) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (!(obj instanceof OnBackInvokedCallback) || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = bwqVar.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj);
    }

    public static final void v(bwq bwqVar, bi1 bi1Var) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (bi1Var == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = bwqVar.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(bi1Var);
    }

    public static final List w(PackageManager packageManager, Intent intent) {
        packageManager.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            List listQueryIntentActivities = packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L));
            listQueryIntentActivities.getClass();
            return listQueryIntentActivities;
        }
        List<ResolveInfo> listQueryIntentActivities2 = packageManager.queryIntentActivities(intent, 0);
        listQueryIntentActivities2.getClass();
        return listQueryIntentActivities2;
    }

    public static final void x(CursorAnchorInfo.Builder builder, zis zisVar) {
        builder.setEditorBoundsInfo(k47.a().setEditorBounds(o41.c0(zisVar)).setHandwritingBounds(o41.c0(zisVar)).build());
    }

    public static void y(InputMethodManager inputMethodManager, View view) {
        inputMethodManager.startStylusHandwriting(view);
    }
}
