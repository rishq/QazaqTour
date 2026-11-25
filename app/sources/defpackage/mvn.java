package defpackage;

import com.qazaqtour.infra.deeplink.navtypes.CameraEntryPoint;
import com.qazaqtour.infra.deeplink.navtypes.LogbookEntryPoint;
import com.qazaqtour.infra.deeplink.navtypes.ResultEntryPoint;
import com.qazaqtour.observations.domain.navigation.UploadEntryPoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class mvn {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;
    public static final /* synthetic */ int[] e;

    static {
        int[] iArr = new int[wnn.values().length];
        try {
            iArr[wnn.WRONG_IDENTIFICATION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[wnn.INCORRECT_DESCRIPTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[wnn.INCORRECT_REFERENCE_IMAGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[wnn.OTHER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
        int[] iArr2 = new int[ResultEntryPoint.values().length];
        try {
            iArr2[ResultEntryPoint.Camera.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ResultEntryPoint.Logbook.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[ResultEntryPoint.Profile.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[ResultEntryPoint.Upload.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
        int[] iArr3 = new int[CameraEntryPoint.values().length];
        try {
            iArr3[CameraEntryPoint.Deeplink.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[CameraEntryPoint.Logbook.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[CameraEntryPoint.Navigator.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[CameraEntryPoint.Result.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[CameraEntryPoint.Profile.ordinal()] = 5;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[CameraEntryPoint.Explore.ordinal()] = 6;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr3[CameraEntryPoint.Notification.ordinal()] = 7;
        } catch (NoSuchFieldError unused15) {
        }
        c = iArr3;
        int[] iArr4 = new int[LogbookEntryPoint.values().length];
        try {
            iArr4[LogbookEntryPoint.Profile.ordinal()] = 1;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr4[LogbookEntryPoint.Camera.ordinal()] = 2;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr4[LogbookEntryPoint.Result.ordinal()] = 3;
        } catch (NoSuchFieldError unused18) {
        }
        d = iArr4;
        int[] iArr5 = new int[UploadEntryPoint.values().length];
        try {
            iArr5[UploadEntryPoint.Logbook.ordinal()] = 1;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr5[UploadEntryPoint.Camera.ordinal()] = 2;
        } catch (NoSuchFieldError unused20) {
        }
        e = iArr5;
    }
}
