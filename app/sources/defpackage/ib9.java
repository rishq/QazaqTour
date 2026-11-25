package defpackage;

import android.os.Build;
import android.util.Pair;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ib9 implements s96 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ib9(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:160:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:162:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:165:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:176:0x031d  */
    /* JADX WARN: Code duplicated, block: B:208:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:218:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a9  */
    @Override // defpackage.s96
    public final void accept(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        boolean z5 = false;
        switch (this.a) {
            case 0:
                uur uurVar = (uur) obj;
                ArrayList arrayList = new ArrayList();
                String str2 = Build.BRAND;
                if (("HUAWEI".equalsIgnoreCase(str2) && "SNE-LX1".equalsIgnoreCase(Build.MODEL)) || ("HONOR".equalsIgnoreCase(str2) && "STK-LX1".equalsIgnoreCase(Build.MODEL))) {
                    z = true;
                } else {
                    String str3 = Build.FINGERPRINT;
                    if (!str3.startsWith("generic") && !str3.startsWith("unknown")) {
                        String str4 = Build.MODEL;
                        if (!str4.contains("google_sdk") && !str4.contains("Emulator") && !str4.contains("Cuttlefish") && !str4.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion") && ((!str2.startsWith("generic") || !Build.DEVICE.startsWith("generic")) && !Build.PRODUCT.equals("google_sdk"))) {
                            Build.HARDWARE.contains("ranchu");
                        }
                    }
                    z = false;
                }
                if (uurVar.a(ImageCaptureRotationOptionQuirk.class, z)) {
                    arrayList.add(new ImageCaptureRotationOptionQuirk());
                }
                if (uurVar.a(SurfaceOrderQuirk.class, true)) {
                    arrayList.add(new SurfaceOrderQuirk());
                }
                HashSet hashSet = CaptureFailedRetryQuirk.a;
                Locale locale = Locale.US;
                String upperCase = str2.toUpperCase(locale);
                String str5 = Build.MODEL;
                if (uurVar.a(CaptureFailedRetryQuirk.class, CaptureFailedRetryQuirk.a.contains(Pair.create(upperCase, str5.toUpperCase(locale))))) {
                    arrayList.add(new CaptureFailedRetryQuirk());
                }
                if (uurVar.a(LowMemoryQuirk.class, LowMemoryQuirk.a.contains(str5.toUpperCase(locale)))) {
                    arrayList.add(new LowMemoryQuirk());
                }
                HashSet hashSet2 = LargeJpegImageQuirk.a;
                if (uurVar.a(LargeJpegImageQuirk.class, "Samsung".equalsIgnoreCase(str2) || ("Vivo".equalsIgnoreCase(str2) && LargeJpegImageQuirk.a.contains(str5.toUpperCase(locale))))) {
                    arrayList.add(new LargeJpegImageQuirk());
                }
                HashSet hashSet3 = IncorrectJpegMetadataQuirk.a;
                if (uurVar.a(IncorrectJpegMetadataQuirk.class, "Samsung".equalsIgnoreCase(str2) && IncorrectJpegMetadataQuirk.a.contains(Build.DEVICE.toUpperCase(locale)))) {
                    arrayList.add(new IncorrectJpegMetadataQuirk());
                }
                HashSet hashSet4 = ImageCaptureFailedForSpecificCombinationQuirk.a;
                if (uurVar.a(ImageCaptureFailedForSpecificCombinationQuirk.class, ("oneplus".equalsIgnoreCase(str2) && "cph2583".equalsIgnoreCase(str5)) || (cix.PROVIDER_GOOGLE.equalsIgnoreCase(str2) && ImageCaptureFailedForSpecificCombinationQuirk.a.contains(str5.toLowerCase())))) {
                    arrayList.add(new ImageCaptureFailedForSpecificCombinationQuirk());
                }
                PreviewGreenTintQuirk previewGreenTintQuirk = PreviewGreenTintQuirk.a;
                previewGreenTintQuirk.getClass();
                if ("motorola".equalsIgnoreCase(str2) && "moto e20".equalsIgnoreCase(str5)) {
                    z5 = true;
                }
                if (uurVar.a(PreviewGreenTintQuirk.class, z5)) {
                    arrayList.add(previewGreenTintQuirk);
                }
                jb9.a = new jkh(arrayList, (byte) 2);
                chj.D("DeviceQuirks", "core DeviceQuirks = " + jkh.f(jb9.a));
                break;
            case 1:
                uur uurVar2 = (uur) obj;
                ArrayList arrayList2 = new ArrayList();
                if (Build.VERSION.SDK_INT < 33) {
                    String str6 = Build.MANUFACTURER;
                    if ("SAMSUNG".equalsIgnoreCase(str6)) {
                        String str7 = Build.DEVICE;
                        if (!"F2Q".equalsIgnoreCase(str7) && !"Q2Q".equalsIgnoreCase(str7)) {
                            z2 = (!"OPPO".equalsIgnoreCase(str6) && "OP4E75L1".equalsIgnoreCase(Build.DEVICE)) || ("LENOVO".equalsIgnoreCase(str6) && "Q706F".equalsIgnoreCase(Build.DEVICE));
                        }
                    } else if ("OPPO".equalsIgnoreCase(str6)) {
                    }
                }
                if (uurVar2.a(SurfaceViewStretchedQuirk.class, z2)) {
                    arrayList2.add(new SurfaceViewStretchedQuirk());
                }
                if ("XIAOMI".equalsIgnoreCase(Build.MANUFACTURER) && "M2101K7AG".equalsIgnoreCase(Build.MODEL)) {
                    z5 = true;
                }
                if (uurVar2.a(SurfaceViewNotCroppedByParentQuirk.class, z5)) {
                    arrayList2.add(new SurfaceViewNotCroppedByParentQuirk());
                }
                kb9.a = new jkh(arrayList2, (byte) 2);
                chj.D("DeviceQuirks", "view DeviceQuirks = " + jkh.f(kb9.a));
                break;
            case 2:
                uur uurVar3 = (uur) obj;
                ArrayList arrayList3 = new ArrayList();
                List list = ImageCapturePixelHDRPlusQuirk.a;
                String str8 = Build.MODEL;
                if (uurVar3.a(ImageCapturePixelHDRPlusQuirk.class, list.contains(str8) && "Google".equals(Build.MANUFACTURER))) {
                    arrayList3.add(new ImageCapturePixelHDRPlusQuirk());
                }
                if (uurVar3.a(ExtraCroppingQuirk.class, ExtraCroppingQuirk.c())) {
                    arrayList3.add(new ExtraCroppingQuirk());
                }
                int i = Nexus4AndroidLTargetAspectRatioQuirk.a;
                String str9 = Build.BRAND;
                "GOOGLE".equalsIgnoreCase(str9);
                if (uurVar3.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                    arrayList3.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                }
                if (uurVar3.a(ExcludedSupportedSizesQuirk.class, ("OnePlus".equalsIgnoreCase(str9) && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) || ("OnePlus".equalsIgnoreCase(str9) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) || (("HUAWEI".equalsIgnoreCase(str9) && "HWANE".equalsIgnoreCase(Build.DEVICE)) || (("SAMSUNG".equalsIgnoreCase(str9) && "ON7XELTE".equalsIgnoreCase(Build.DEVICE)) || (("SAMSUNG".equalsIgnoreCase(str9) && "J7XELTE".equalsIgnoreCase(Build.DEVICE)) || (("REDMI".equalsIgnoreCase(str9) && "joyeuse".equalsIgnoreCase(Build.DEVICE)) || ExcludedSupportedSizesQuirk.c() || ExcludedSupportedSizesQuirk.b())))))) {
                    arrayList3.add(new ExcludedSupportedSizesQuirk());
                }
                List list2 = CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.a;
                Locale locale2 = Locale.US;
                if (uurVar3.a(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class, list2.contains(str8.toUpperCase(locale2)))) {
                    arrayList3.add(new CrashWhenTakingPhotoWithAutoFlashAEModeQuirk());
                }
                List list3 = PreviewPixelHDRnetQuirk.a;
                String str10 = Build.MANUFACTURER;
                if (uurVar3.a(PreviewPixelHDRnetQuirk.class, "Google".equals(str10) && PreviewPixelHDRnetQuirk.a.contains(Build.DEVICE.toLowerCase(Locale.getDefault())))) {
                    arrayList3.add(new PreviewPixelHDRnetQuirk());
                }
                if (uurVar3.a(StillCaptureFlashStopRepeatingQuirk.class, "SAMSUNG".equals(str10.toUpperCase(locale2)) && str8.toUpperCase(locale2).startsWith("SM-A716"))) {
                    arrayList3.add(new StillCaptureFlashStopRepeatingQuirk());
                }
                dtx dtxVar = ExtraSupportedSurfaceCombinationsQuirk.a;
                String str11 = Build.DEVICE;
                if ("heroqltevzw".equalsIgnoreCase(str11) || "heroqltetmo".equalsIgnoreCase(str11)) {
                    z3 = true;
                } else {
                    if ((!cix.PROVIDER_GOOGLE.equalsIgnoreCase(str9) ? false : ExtraSupportedSurfaceCombinationsQuirk.c.contains(str8.toUpperCase(locale2))) || ExtraSupportedSurfaceCombinationsQuirk.b()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                if (uurVar3.a(ExtraSupportedSurfaceCombinationsQuirk.class, z3)) {
                    arrayList3.add(new ExtraSupportedSurfaceCombinationsQuirk());
                }
                if (uurVar3.a(FlashAvailabilityBufferUnderflowQuirk.class, FlashAvailabilityBufferUnderflowQuirk.a.contains(new Pair(str10.toLowerCase(locale2), str8.toLowerCase(locale2))))) {
                    arrayList3.add(new FlashAvailabilityBufferUnderflowQuirk());
                }
                if (uurVar3.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, "Huawei".equalsIgnoreCase(str9) && "mha-l29".equalsIgnoreCase(str8))) {
                    arrayList3.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                }
                if (uurVar3.a(TextureViewIsClosedQuirk.class, false)) {
                    arrayList3.add(new TextureViewIsClosedQuirk());
                }
                if (uurVar3.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                    arrayList3.add(new CaptureSessionOnClosedNotCalledQuirk());
                }
                if (uurVar3.a(TorchIsClosedAfterImageCapturingQuirk.class, TorchIsClosedAfterImageCapturingQuirk.a.contains(str8.toLowerCase(locale2)))) {
                    arrayList3.add(new TorchIsClosedAfterImageCapturingQuirk());
                }
                List list4 = ZslDisablerQuirk.a;
                if (uurVar3.a(ZslDisablerQuirk.class, ("samsung".equalsIgnoreCase(str9) && ZslDisablerQuirk.b(ZslDisablerQuirk.a)) || ("xiaomi".equalsIgnoreCase(str9) && ZslDisablerQuirk.b(ZslDisablerQuirk.b)))) {
                    arrayList3.add(new ZslDisablerQuirk());
                }
                if (uurVar3.a(ExtraSupportedOutputSizeQuirk.class, "motorola".equalsIgnoreCase(str9) && "moto e5 play".equalsIgnoreCase(str8))) {
                    arrayList3.add(new ExtraSupportedOutputSizeQuirk());
                }
                List list5 = InvalidVideoProfilesQuirk.a;
                if ("samsung".equalsIgnoreCase(str9) && Build.ID.toLowerCase(Locale.ROOT).startsWith("tp1a")) {
                    z4 = true;
                } else {
                    List list6 = InvalidVideoProfilesQuirk.a;
                    Locale locale3 = Locale.ROOT;
                    if (list6.contains(str8.toLowerCase(locale3))) {
                        String str12 = Build.ID;
                        if (str12.toLowerCase(locale3).startsWith("tp1a") || str12.toLowerCase(locale3).startsWith("td1a")) {
                            z4 = true;
                        } else if (!"redmi".equalsIgnoreCase(str9) || "xiaomi".equalsIgnoreCase(str9)) {
                            str = Build.ID;
                            if (!str.toLowerCase(locale3).startsWith("tkq1") || str.toLowerCase(locale3).startsWith("tp1a")) {
                                z4 = true;
                            } else if ((!InvalidVideoProfilesQuirk.b.contains(str8.toLowerCase(locale3)) && Build.VERSION.SDK_INT == 33) || (InvalidVideoProfilesQuirk.c.contains(str8.toLowerCase(locale3)) && Build.VERSION.SDK_INT == 33)) {
                                z4 = true;
                            }
                        } else {
                            z4 = !InvalidVideoProfilesQuirk.b.contains(str8.toLowerCase(locale3)) ? false : false;
                        }
                    } else {
                        if ("redmi".equalsIgnoreCase(str9)) {
                            str = Build.ID;
                            if (str.toLowerCase(locale3).startsWith("tkq1")) {
                            }
                        } else {
                            str = Build.ID;
                            if (str.toLowerCase(locale3).startsWith("tkq1")) {
                            }
                        }
                        z4 = true;
                    }
                }
                if (uurVar3.a(InvalidVideoProfilesQuirk.class, z4)) {
                    arrayList3.add(new InvalidVideoProfilesQuirk());
                }
                if (uurVar3.a(Preview3AThreadCrashQuirk.class, "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE))) {
                    arrayList3.add(new Preview3AThreadCrashQuirk());
                }
                if (uurVar3.a(SmallDisplaySizeQuirk.class, SmallDisplaySizeQuirk.a.containsKey(str8.toUpperCase(locale2)))) {
                    arrayList3.add(new SmallDisplaySizeQuirk());
                }
                if (uurVar3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                    arrayList3.add(PreviewUnderExposureQuirk.a);
                }
                if (cix.PROVIDER_GOOGLE.equalsIgnoreCase(str9) && Build.VERSION.SDK_INT >= 35) {
                    z5 = true;
                }
                if (uurVar3.a(CaptureSessionShouldUseMrirQuirk.class, z5)) {
                    arrayList3.add(new CaptureSessionShouldUseMrirQuirk());
                }
                lb9.a = new jkh(arrayList3, (byte) 2);
                chj.D("DeviceQuirks", "camera2 DeviceQuirks = " + jkh.f(lb9.a));
                break;
            default:
                break;
        }
    }
}
