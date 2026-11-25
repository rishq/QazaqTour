package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.TypedArray;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Bundle;
import android.util.Size;
import android.view.SurfaceHolder;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yfc implements ufc {
    public static final xfc j = new xfc();
    public final Context b;
    public final String c;
    public final r34 d;
    public final v2y e;
    public final v2y f;
    public final v2y g;
    public final v2y h;
    public final v2y i;

    public yfc(Context context, String str, r34 r34Var) {
        context.getClass();
        str.getClass();
        r34Var.getClass();
        this.b = context;
        this.c = str;
        this.d = r34Var;
        final byte b = 2;
        this.e = myh.b(new Function0(this) { // from class: vfc
            public final /* synthetic */ yfc c;

            {
                this.c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws CameraUnavailableException {
                String string;
                byte b2 = b;
                Boolean bool = null;
                ny3Var = null;
                ny3Var = null;
                ny3 ny3Var = null;
                yfc yfcVar = this.c;
                switch (b2) {
                    case 0:
                        hx9 hx9VarD = hx9.d((g24) yfcVar.g.getValue());
                        oo3.D("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", Build.VERSION.SDK_INT >= 33);
                        return ((gx9) hx9VarD.a).b();
                    case 1:
                        Context context2 = yfcVar.b;
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr == null) {
                                bool = Boolean.FALSE;
                            } else {
                                int i = 0;
                                while (true) {
                                    if ((i < serviceInfoArr.length) == true) {
                                        int i2 = i + 1;
                                        try {
                                            Bundle bundle = serviceInfoArr[i].metaData;
                                            if (bundle == null || bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") == null) {
                                                i = i2;
                                            } else {
                                                bool = Boolean.TRUE;
                                            }
                                        } catch (ArrayIndexOutOfBoundsException e) {
                                            wg3.r(e.getMessage());
                                            return null;
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        return Boolean.valueOf(Intrinsics.f(bool, Boolean.FALSE));
                    case 2:
                        Context context3 = yfcVar.b;
                        ny3 ny3Var2 = Build.VERSION.SDK_INT >= 35 ? new ny3(context3) : null;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr2) {
                                    Bundle bundle2 = serviceInfo.metaData;
                                    if (bundle2 != null && (string = bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 != null) {
                                            k530.f("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                            return null;
                                        }
                                        str2 = string;
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        ny3Var = (ny3) Class.forName(str2).getConstructor(Context.class).newInstance(context3);
                                    } catch (Exception e2) {
                                        i1f.n("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e2);
                                        return null;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                        String str3 = yfcVar.c;
                        ArrayList arrayList = new ArrayList();
                        if (ny3Var != null) {
                            arrayList.add(new my3(ny3Var.a, str3));
                        }
                        if (ny3Var2 != null) {
                            try {
                                arrayList.add(new my3(ny3Var2.a, str3));
                                break;
                            } catch (UnsupportedOperationException unused3) {
                            }
                        }
                        return new vw(arrayList);
                    case 3:
                        return yfc.a(yfcVar);
                    default:
                        try {
                            return yfcVar.d.b(yfcVar.c);
                        } catch (CameraAccessExceptionCompat e3) {
                            throw new CameraUnavailableException(e3);
                        }
                }
            }
        });
        final byte b2 = 3;
        this.f = myh.b(new Function0(this) { // from class: vfc
            public final /* synthetic */ yfc c;

            {
                this.c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws CameraUnavailableException {
                String string;
                byte b3 = b2;
                Boolean bool = null;
                ny3Var = null;
                ny3Var = null;
                ny3 ny3Var = null;
                yfc yfcVar = this.c;
                switch (b3) {
                    case 0:
                        hx9 hx9VarD = hx9.d((g24) yfcVar.g.getValue());
                        oo3.D("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", Build.VERSION.SDK_INT >= 33);
                        return ((gx9) hx9VarD.a).b();
                    case 1:
                        Context context2 = yfcVar.b;
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr == null) {
                                bool = Boolean.FALSE;
                            } else {
                                int i = 0;
                                while (true) {
                                    if ((i < serviceInfoArr.length) == true) {
                                        int i2 = i + 1;
                                        try {
                                            Bundle bundle = serviceInfoArr[i].metaData;
                                            if (bundle == null || bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") == null) {
                                                i = i2;
                                            } else {
                                                bool = Boolean.TRUE;
                                            }
                                        } catch (ArrayIndexOutOfBoundsException e) {
                                            wg3.r(e.getMessage());
                                            return null;
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        return Boolean.valueOf(Intrinsics.f(bool, Boolean.FALSE));
                    case 2:
                        Context context3 = yfcVar.b;
                        ny3 ny3Var2 = Build.VERSION.SDK_INT >= 35 ? new ny3(context3) : null;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr2) {
                                    Bundle bundle2 = serviceInfo.metaData;
                                    if (bundle2 != null && (string = bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 != null) {
                                            k530.f("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                            return null;
                                        }
                                        str2 = string;
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        ny3Var = (ny3) Class.forName(str2).getConstructor(Context.class).newInstance(context3);
                                    } catch (Exception e2) {
                                        i1f.n("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e2);
                                        return null;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                        String str3 = yfcVar.c;
                        ArrayList arrayList = new ArrayList();
                        if (ny3Var != null) {
                            arrayList.add(new my3(ny3Var.a, str3));
                        }
                        if (ny3Var2 != null) {
                            try {
                                arrayList.add(new my3(ny3Var2.a, str3));
                                break;
                            } catch (UnsupportedOperationException unused3) {
                            }
                        }
                        return new vw(arrayList);
                    case 3:
                        return yfc.a(yfcVar);
                    default:
                        try {
                            return yfcVar.d.b(yfcVar.c);
                        } catch (CameraAccessExceptionCompat e3) {
                            throw new CameraUnavailableException(e3);
                        }
                }
            }
        });
        final byte b3 = 4;
        this.g = myh.b(new Function0(this) { // from class: vfc
            public final /* synthetic */ yfc c;

            {
                this.c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws CameraUnavailableException {
                String string;
                byte b4 = b3;
                Boolean bool = null;
                ny3Var = null;
                ny3Var = null;
                ny3 ny3Var = null;
                yfc yfcVar = this.c;
                switch (b4) {
                    case 0:
                        hx9 hx9VarD = hx9.d((g24) yfcVar.g.getValue());
                        oo3.D("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", Build.VERSION.SDK_INT >= 33);
                        return ((gx9) hx9VarD.a).b();
                    case 1:
                        Context context2 = yfcVar.b;
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr == null) {
                                bool = Boolean.FALSE;
                            } else {
                                int i = 0;
                                while (true) {
                                    if ((i < serviceInfoArr.length) == true) {
                                        int i2 = i + 1;
                                        try {
                                            Bundle bundle = serviceInfoArr[i].metaData;
                                            if (bundle == null || bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") == null) {
                                                i = i2;
                                            } else {
                                                bool = Boolean.TRUE;
                                            }
                                        } catch (ArrayIndexOutOfBoundsException e) {
                                            wg3.r(e.getMessage());
                                            return null;
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        return Boolean.valueOf(Intrinsics.f(bool, Boolean.FALSE));
                    case 2:
                        Context context3 = yfcVar.b;
                        ny3 ny3Var2 = Build.VERSION.SDK_INT >= 35 ? new ny3(context3) : null;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr2) {
                                    Bundle bundle2 = serviceInfo.metaData;
                                    if (bundle2 != null && (string = bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 != null) {
                                            k530.f("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                            return null;
                                        }
                                        str2 = string;
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        ny3Var = (ny3) Class.forName(str2).getConstructor(Context.class).newInstance(context3);
                                    } catch (Exception e2) {
                                        i1f.n("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e2);
                                        return null;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                        String str3 = yfcVar.c;
                        ArrayList arrayList = new ArrayList();
                        if (ny3Var != null) {
                            arrayList.add(new my3(ny3Var.a, str3));
                        }
                        if (ny3Var2 != null) {
                            try {
                                arrayList.add(new my3(ny3Var2.a, str3));
                                break;
                            } catch (UnsupportedOperationException unused3) {
                            }
                        }
                        return new vw(arrayList);
                    case 3:
                        return yfc.a(yfcVar);
                    default:
                        try {
                            return yfcVar.d.b(yfcVar.c);
                        } catch (CameraAccessExceptionCompat e3) {
                            throw new CameraUnavailableException(e3);
                        }
                }
            }
        });
        final byte b4 = 0;
        this.h = myh.b(new Function0(this) { // from class: vfc
            public final /* synthetic */ yfc c;

            {
                this.c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws CameraUnavailableException {
                String string;
                byte b5 = b4;
                Boolean bool = null;
                ny3Var = null;
                ny3Var = null;
                ny3 ny3Var = null;
                yfc yfcVar = this.c;
                switch (b5) {
                    case 0:
                        hx9 hx9VarD = hx9.d((g24) yfcVar.g.getValue());
                        oo3.D("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", Build.VERSION.SDK_INT >= 33);
                        return ((gx9) hx9VarD.a).b();
                    case 1:
                        Context context2 = yfcVar.b;
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr == null) {
                                bool = Boolean.FALSE;
                            } else {
                                int i = 0;
                                while (true) {
                                    if ((i < serviceInfoArr.length) == true) {
                                        int i2 = i + 1;
                                        try {
                                            Bundle bundle = serviceInfoArr[i].metaData;
                                            if (bundle == null || bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") == null) {
                                                i = i2;
                                            } else {
                                                bool = Boolean.TRUE;
                                            }
                                        } catch (ArrayIndexOutOfBoundsException e) {
                                            wg3.r(e.getMessage());
                                            return null;
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        return Boolean.valueOf(Intrinsics.f(bool, Boolean.FALSE));
                    case 2:
                        Context context3 = yfcVar.b;
                        ny3 ny3Var2 = Build.VERSION.SDK_INT >= 35 ? new ny3(context3) : null;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr2) {
                                    Bundle bundle2 = serviceInfo.metaData;
                                    if (bundle2 != null && (string = bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 != null) {
                                            k530.f("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                            return null;
                                        }
                                        str2 = string;
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        ny3Var = (ny3) Class.forName(str2).getConstructor(Context.class).newInstance(context3);
                                    } catch (Exception e2) {
                                        i1f.n("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e2);
                                        return null;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                        String str3 = yfcVar.c;
                        ArrayList arrayList = new ArrayList();
                        if (ny3Var != null) {
                            arrayList.add(new my3(ny3Var.a, str3));
                        }
                        if (ny3Var2 != null) {
                            try {
                                arrayList.add(new my3(ny3Var2.a, str3));
                                break;
                            } catch (UnsupportedOperationException unused3) {
                            }
                        }
                        return new vw(arrayList);
                    case 3:
                        return yfc.a(yfcVar);
                    default:
                        try {
                            return yfcVar.d.b(yfcVar.c);
                        } catch (CameraAccessExceptionCompat e3) {
                            throw new CameraUnavailableException(e3);
                        }
                }
            }
        });
        final byte b5 = 1;
        this.i = myh.b(new Function0(this) { // from class: vfc
            public final /* synthetic */ yfc c;

            {
                this.c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws CameraUnavailableException {
                String string;
                byte b6 = b5;
                Boolean bool = null;
                ny3Var = null;
                ny3Var = null;
                ny3 ny3Var = null;
                yfc yfcVar = this.c;
                switch (b6) {
                    case 0:
                        hx9 hx9VarD = hx9.d((g24) yfcVar.g.getValue());
                        oo3.D("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", Build.VERSION.SDK_INT >= 33);
                        return ((gx9) hx9VarD.a).b();
                    case 1:
                        Context context2 = yfcVar.b;
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr == null) {
                                bool = Boolean.FALSE;
                            } else {
                                int i = 0;
                                while (true) {
                                    if ((i < serviceInfoArr.length) == true) {
                                        int i2 = i + 1;
                                        try {
                                            Bundle bundle = serviceInfoArr[i].metaData;
                                            if (bundle == null || bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") == null) {
                                                i = i2;
                                            } else {
                                                bool = Boolean.TRUE;
                                            }
                                        } catch (ArrayIndexOutOfBoundsException e) {
                                            wg3.r(e.getMessage());
                                            return null;
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        return Boolean.valueOf(Intrinsics.f(bool, Boolean.FALSE));
                    case 2:
                        Context context3 = yfcVar.b;
                        ny3 ny3Var2 = Build.VERSION.SDK_INT >= 35 ? new ny3(context3) : null;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr2) {
                                    Bundle bundle2 = serviceInfo.metaData;
                                    if (bundle2 != null && (string = bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 != null) {
                                            k530.f("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                            return null;
                                        }
                                        str2 = string;
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        ny3Var = (ny3) Class.forName(str2).getConstructor(Context.class).newInstance(context3);
                                    } catch (Exception e2) {
                                        i1f.n("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e2);
                                        return null;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                        String str3 = yfcVar.c;
                        ArrayList arrayList = new ArrayList();
                        if (ny3Var != null) {
                            arrayList.add(new my3(ny3Var.a, str3));
                        }
                        if (ny3Var2 != null) {
                            try {
                                arrayList.add(new my3(ny3Var2.a, str3));
                                break;
                            } catch (UnsupportedOperationException unused3) {
                            }
                        }
                        return new vw(arrayList);
                    case 3:
                        return yfc.a(yfcVar);
                    default:
                        try {
                            return yfcVar.d.b(yfcVar.c);
                        } catch (CameraAccessExceptionCompat e3) {
                            throw new CameraUnavailableException(e3);
                        }
                }
            }
        });
    }

    public static final CameraDevice.CameraDeviceSetup a(yfc yfcVar) {
        r34 r34Var = yfcVar.d;
        CameraManager cameraManager = (CameraManager) r34Var.a.b;
        String str = yfcVar.c;
        if (cameraManager.isCameraDeviceSetupSupported(str)) {
            return ((CameraManager) r34Var.a.b).getCameraDeviceSetup(str);
        }
        return null;
    }

    @Override // defpackage.ufc
    public final boolean b(gqv gqvVar) throws Exception {
        boolean zIsTerminated;
        long j2;
        wfc wfcVar;
        DynamicRangeProfiles dynamicRangeProfilesF;
        OutputConfiguration outputConfiguration;
        ArrayList<vu2> arrayList = gqvVar.a;
        y74 y74Var = gqvVar.g;
        ArrayList<AutoCloseable> arrayList2 = new ArrayList(jz4.q(10, arrayList));
        for (vu2 vu2Var : arrayList) {
            if (((Boolean) this.i.getValue()).booleanValue()) {
                vu2Var.getClass();
                bt8 bt8Var = vu2Var.a;
                Class cls = bt8Var.j;
                StringBuilder sb = new StringBuilder("toDeferredOutputConfiguration: surface containerClass = ");
                Class cls2 = bt8Var.j;
                Size size = bt8Var.h;
                sb.append(cls2);
                chj.D("FeatureCombinationQueryImpl", sb.toString());
                if (cls == null) {
                    outputConfiguration = new OutputConfiguration(bt8Var.i, size);
                } else {
                    if (size == null) {
                        k530.l("Required value was null.");
                        return false;
                    }
                    outputConfiguration = new OutputConfiguration(size, cls);
                }
                wfcVar = new wfc(outputConfiguration, null);
            } else {
                vu2Var.getClass();
                bt8 bt8Var2 = vu2Var.a;
                Class cls3 = bt8Var2.j;
                if (Intrinsics.f(cls3, MediaCodec.class)) {
                    j2 = 65536;
                } else if (Intrinsics.f(cls3, SurfaceHolder.class)) {
                    j2 = 2048;
                } else {
                    j2 = Intrinsics.f(cls3, SurfaceTexture.class) ? 256L : 0L;
                }
                StringBuilder sb2 = new StringBuilder("toConcreteOutputConfiguration: surface containerClass = ");
                Class cls4 = bt8Var2.j;
                Size size2 = bt8Var2.h;
                sb2.append(cls4);
                sb2.append(", usageFlag = ");
                sb2.append(j2);
                chj.D("FeatureCombinationQueryImpl", sb2.toString());
                ImageReader imageReaderNewInstance = ImageReader.newInstance(size2.getWidth(), size2.getHeight(), bt8Var2.i, 1, j2);
                imageReaderNewInstance.getClass();
                wfcVar = new wfc(new OutputConfiguration(imageReaderNewInstance.getSurface()), imageReaderNewInstance);
            }
            if (vu2Var.a.j != null && (dynamicRangeProfilesF = dx9.f(this.h.getValue())) != null) {
                Long lA = ex9.a(vu2Var.e, dynamicRangeProfilesF);
                if (lA == null) {
                    k530.l("Required value was null.");
                    return false;
                }
                wfcVar.b.setDynamicRangeProfile(lA.longValue());
            }
            arrayList2.add(wfcVar);
        }
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((wfc) it.next()).b);
        }
        SessionConfiguration sessionConfiguration = new SessionConfiguration(0, arrayList3, pg9.b(), j);
        CameraDevice.CameraDeviceSetup cameraDeviceSetup = (CameraDevice.CameraDeviceSetup) this.f.getValue();
        if (cameraDeviceSetup == null) {
            sessionConfiguration = null;
        } else {
            CaptureRequest.Builder builderCreateCaptureRequest = cameraDeviceSetup.createCaptureRequest(y74Var.c);
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, y74Var.a());
            if (y74Var.c() == 2) {
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
            }
            sessionConfiguration.setSessionParameters(builderCreateCaptureRequest.build());
        }
        if (sessionConfiguration == null) {
            return false;
        }
        int i = ((q24) this.e.getValue()).a(sessionConfiguration).c;
        StringBuilder sbO = fbu.o(i, "isSupported: supported = ", " for session config with ");
        StringBuilder sb3 = new StringBuilder("sessionParameters=[");
        sb3.append("fpsRange=" + y74Var.a());
        sb3.append(", previewStabilizationMode=" + y74Var.c());
        sb3.append("], outputConfigurations=[");
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            vu2 vu2Var2 = (vu2) obj;
            if (i2 != 0) {
                sb3.append(",");
            }
            StringBuilder sb4 = new StringBuilder("{format=");
            bt8 bt8Var3 = vu2Var2.a;
            sb4.append(bt8Var3.i);
            sb4.append(", size=");
            sb4.append(bt8Var3.h);
            sb4.append(", dynamicRange=");
            sb4.append(vu2Var2.e);
            sb4.append(", class=");
            sb4.append(bt8Var3.j);
            sb4.append(CoreConstants.CURLY_RIGHT);
            sb3.append(sb4.toString());
            i2 = i3;
        }
        sb3.append("]");
        sbO.append(sb3.toString());
        chj.D("FeatureCombinationQueryImpl", sbO.toString());
        boolean z = i == 1;
        for (AutoCloseable autoCloseable : arrayList2) {
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else if (autoCloseable instanceof ExecutorService) {
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z2 = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z2) {
                                executorService.shutdownNow();
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
            } else {
                if (!(autoCloseable instanceof MediaMetadataRetriever)) {
                    qfu.e();
                    return false;
                }
                ((MediaMetadataRetriever) autoCloseable).release();
            }
        }
        return z;
    }
}
