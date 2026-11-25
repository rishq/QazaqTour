package defpackage;

import android.app.ActivityOptions;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.RectF;
import android.hardware.camera2.CaptureRequest;
import android.health.connect.HealthConnectException;
import android.health.connect.datatypes.DataOrigin;
import android.health.connect.datatypes.Metadata;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.text.GraphemeClusterSegmentFinder;
import android.text.Layout;
import android.util.Log;
import android.view.SurfaceView;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import android.widget.TextView;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n7 {
    public static final Metadata A(l2l l2lVar) {
        Metadata.Builder builder = new Metadata.Builder();
        builder.setLastModifiedTime(l2lVar.c);
        builder.setId(l2lVar.a);
        DataOrigin.Builder builder2 = new DataOrigin.Builder();
        builder2.setPackageName("");
        DataOrigin dataOriginBuild = builder2.build();
        dataOriginBuild.getClass();
        builder.setDataOrigin(dataOriginBuild);
        builder.setClientRecordId(null);
        builder.setClientRecordVersion(0L);
        Integer num = (Integer) eug.p.get(0);
        builder.setRecordingMethod(num != null ? num.intValue() : 0);
        Metadata metadataBuild = builder.build();
        metadataBuild.getClass();
        return metadataBuild;
    }

    public static final void a(CursorAnchorInfo.Builder builder, eny enyVar, zis zisVar) {
        if (zisVar.g()) {
            return;
        }
        tel telVar = enyVar.b;
        int i = telVar.f - 1;
        if (i < 0) {
            i = 0;
        }
        int iD = ixr.d(telVar.e(zisVar.b), 0, i);
        int iD2 = ixr.d(telVar.e(zisVar.d), 0, i);
        if (iD > iD2) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(enyVar.f(iD), telVar.f(iD), enyVar.g(iD), telVar.b(iD));
            if (iD == iD2) {
                return;
            } else {
                iD++;
            }
        }
    }

    public static boolean b(NotificationManager notificationManager) {
        return notificationManager.canUseFullScreenIntent();
    }

    public static Context c(int i, Context context) {
        return context.createDeviceContext(i);
    }

    public static int d(HandwritingGesture handwritingGesture, ucr ucrVar) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        ucrVar.invoke(new g45(fallbackText, 1));
        return 5;
    }

    public static float e(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getAxisVelocity(i);
    }

    public static int f(Context context) {
        return context.getDeviceId();
    }

    public static int g(Context context) {
        return context.getDeviceId();
    }

    public static int[] h(bny bnyVar, RectF rectF, int i, final r0 r0Var) {
        return bnyVar.f.getRangeForRect(rectF, i == 1 ? new di1(new g620((Object) bnyVar.f.getText(), (Object) bnyVar.j(), (byte) 2)) : new GraphemeClusterSegmentFinder(bnyVar.f.getText(), bnyVar.a), new Layout.TextInclusionStrategy() { // from class: r61
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) r0Var.invoke(rectF2, rectF3)).booleanValue();
            }
        });
    }

    public static float i(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHandwritingGestureLineMargin();
    }

    public static float j(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHandwritingSlop();
    }

    public static int k(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i, i2, i3);
    }

    public static int l(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i, i2, i3);
    }

    public static boolean m(Bitmap bitmap) {
        return bitmap.hasGainmap();
    }

    public static boolean n(AccessibilityManager accessibilityManager) {
        return accessibilityManager.isRequestFromAccessibilityTool();
    }

    public static final ColorSpace o(h05 h05Var) {
        if (Intrinsics.f(h05Var, j05.v)) {
            return ColorSpace.get(ColorSpace.Named.BT2020_HLG);
        }
        if (Intrinsics.f(h05Var, j05.w)) {
            return ColorSpace.get(ColorSpace.Named.BT2020_PQ);
        }
        return null;
    }

    public static void p(long j, vf1 vf1Var, boolean z, ucr ucrVar) {
        if (z) {
            int i = tny.c;
            int iCharCount = (int) (j >> 32);
            int iCharCount2 = (int) (j & 4294967295L);
            int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(vf1Var, iCharCount) : 10;
            int iCodePointAt = iCharCount2 < vf1Var.c.length() ? Character.codePointAt(vf1Var, iCharCount2) : 10;
            if (u84.M(iCodePointBefore) && (u84.L(iCodePointAt) || u84.K(iCodePointAt))) {
                do {
                    iCharCount -= Character.charCount(iCodePointBefore);
                    if (iCharCount == 0) {
                        break;
                    } else {
                        iCodePointBefore = Character.codePointBefore(vf1Var, iCharCount);
                    }
                } while (u84.M(iCodePointBefore));
                j = uny.a(iCharCount, iCharCount2);
            } else if (u84.M(iCodePointAt) && (u84.L(iCodePointBefore) || u84.K(iCodePointBefore))) {
                do {
                    iCharCount2 += Character.charCount(iCodePointAt);
                    if (iCharCount2 == vf1Var.c.length()) {
                        break;
                    } else {
                        iCodePointAt = Character.codePointAt(vf1Var, iCharCount2);
                    }
                } while (u84.M(iCodePointAt));
                j = uny.a(iCharCount, iCharCount2);
            }
        }
        int i2 = (int) (4294967295L & j);
        ucrVar.invoke(new jif(new ky9[]{new duv(i2, i2), new qv8(tny.d(j), 0)}));
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0264  */
    public static int q(x5i x5iVar, HandwritingGesture handwritingGesture, lly llyVar, zj20 zj20Var, ucr ucrVar) {
        long jH;
        int i;
        fny fnyVarH;
        fny fnyVarH2;
        dny dnyVar;
        vf1 vf1Var = x5iVar.j;
        if (vf1Var == null) {
            return 3;
        }
        fny fnyVarH3 = x5iVar.h();
        if (!vf1Var.equals((fnyVarH3 == null || (dnyVar = fnyVarH3.a.a) == null) ? null : dnyVar.a)) {
            return 3;
        }
        if (handwritingGesture instanceof SelectGesture) {
            SelectGesture selectGesture = (SelectGesture) handwritingGesture;
            long jA = u84.A(x5iVar, o41.d0(selectGesture.getSelectionArea()), selectGesture.getGranularity() == 1 ? 1 : 0);
            if (tny.c(jA)) {
                return d(selectGesture, ucrVar);
            }
            ucrVar.invoke(new duv((int) (jA >> 32), (int) (jA & 4294967295L)));
            if (llyVar != null) {
                llyVar.e(true);
                return 1;
            }
        } else {
            if (handwritingGesture instanceof DeleteGesture) {
                DeleteGesture deleteGesture = (DeleteGesture) handwritingGesture;
                int i2 = deleteGesture.getGranularity() != 1 ? 0 : 1;
                long jA2 = u84.A(x5iVar, o41.d0(deleteGesture.getDeletionArea()), i2);
                if (tny.c(jA2)) {
                    return d(deleteGesture, ucrVar);
                }
                p(jA2, vf1Var, i2 == 1, ucrVar);
                return 1;
            }
            if (!(handwritingGesture instanceof SelectRangeGesture)) {
                if (handwritingGesture instanceof DeleteRangeGesture) {
                    DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) handwritingGesture;
                    int i3 = deleteRangeGesture.getGranularity() != 1 ? 0 : 1;
                    long jB = u84.B(x5iVar, o41.d0(deleteRangeGesture.getDeletionStartArea()), o41.d0(deleteRangeGesture.getDeletionEndArea()), i3);
                    if (tny.c(jB)) {
                        return d(deleteRangeGesture, ucrVar);
                    }
                    p(jB, vf1Var, i3 == 1, ucrVar);
                    return 1;
                }
                if (handwritingGesture instanceof JoinOrSplitGesture) {
                    JoinOrSplitGesture joinOrSplitGesture = (JoinOrSplitGesture) handwritingGesture;
                    if (zj20Var == null) {
                        return d(joinOrSplitGesture, ucrVar);
                    }
                    int iZ = u84.z(x5iVar, u84.P(joinOrSplitGesture.getJoinOrSplitPoint()), zj20Var);
                    if (iZ == -1 || ((fnyVarH2 = x5iVar.h()) != null && u84.J(fnyVarH2.a, iZ))) {
                        return d(joinOrSplitGesture, ucrVar);
                    }
                    int iCharCount = iZ;
                    while (iCharCount > 0) {
                        int iCodePointBefore = Character.codePointBefore(vf1Var, iCharCount);
                        if (!u84.L(iCodePointBefore)) {
                            break;
                        }
                        iCharCount -= Character.charCount(iCodePointBefore);
                    }
                    while (iZ < vf1Var.c.length()) {
                        int iCodePointAt = Character.codePointAt(vf1Var, iZ);
                        if (!u84.L(iCodePointAt)) {
                            break;
                        }
                        iZ += Character.charCount(iCodePointAt);
                    }
                    long jA3 = uny.a(iCharCount, iZ);
                    if (!tny.c(jA3)) {
                        p(jA3, vf1Var, false, ucrVar);
                        return 1;
                    }
                    int i4 = (int) (jA3 >> 32);
                    ucrVar.invoke(new jif(new ky9[]{new duv(i4, i4), new g45(ServerSentEventKt.SPACE, 1)}));
                    return 1;
                }
                if (handwritingGesture instanceof InsertGesture) {
                    InsertGesture insertGesture = (InsertGesture) handwritingGesture;
                    if (zj20Var == null) {
                        return d(insertGesture, ucrVar);
                    }
                    int iZ2 = u84.z(x5iVar, u84.P(insertGesture.getInsertionPoint()), zj20Var);
                    if (iZ2 == -1 || ((fnyVarH = x5iVar.h()) != null && u84.J(fnyVarH.a, iZ2))) {
                        return d(insertGesture, ucrVar);
                    }
                    ucrVar.invoke(new jif(new ky9[]{new duv(iZ2, iZ2), new g45(insertGesture.getTextToInsert(), 1)}));
                    return 1;
                }
                if (!(handwritingGesture instanceof RemoveSpaceGesture)) {
                    return 2;
                }
                RemoveSpaceGesture removeSpaceGesture = (RemoveSpaceGesture) handwritingGesture;
                fny fnyVarH4 = x5iVar.h();
                eny enyVar = fnyVarH4 != null ? fnyVarH4.a : null;
                long jP = u84.P(removeSpaceGesture.getStartPoint());
                long jP2 = u84.P(removeSpaceGesture.getEndPoint());
                guh guhVarG = x5iVar.g();
                if (enyVar != null) {
                    tel telVar = enyVar.b;
                    if (guhVarG == null) {
                        jH = tny.b;
                    } else {
                        long jX = guhVarG.x(jP);
                        long jX2 = guhVarG.x(jP2);
                        int iY = u84.y(telVar, jX, zj20Var);
                        int iY2 = u84.y(telVar, jX2, zj20Var);
                        if (iY != -1) {
                            if (iY2 != -1) {
                                iY = Math.min(iY, iY2);
                            }
                            iY2 = iY;
                        } else if (iY2 == -1) {
                            jH = tny.b;
                        }
                        float fB = (telVar.b(iY2) + telVar.f(iY2)) / 2.0f;
                        int i5 = (int) (jX >> 32);
                        int i6 = (int) (jX2 >> 32);
                        jH = telVar.h(new zis(Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)), fB - 0.1f, Math.max(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)), fB + 0.1f), 0, fb20.s);
                    }
                } else {
                    jH = tny.b;
                }
                if (tny.c(jH)) {
                    return d(removeSpaceGesture, ucrVar);
                }
                cls clsVar = new cls();
                clsVar.b = -1;
                cls clsVar2 = new cls();
                clsVar2.b = -1;
                String strG = new Regex("\\s+").g(vf1Var.subSequence(tny.f(jH), tny.e(jH)).c, new uxd((Object) clsVar, (Object) clsVar2, (byte) 11));
                int i7 = clsVar.b;
                if (i7 == -1 || (i = clsVar2.b) == -1) {
                    return d(removeSpaceGesture, ucrVar);
                }
                int i8 = (int) (jH >> 32);
                ucrVar.invoke(new jif(new ky9[]{new duv(i8 + i7, i8 + i), new g45(strG.substring(i7, strG.length() - (tny.d(jH) - clsVar2.b)), 1)}));
                return 1;
            }
            SelectRangeGesture selectRangeGesture = (SelectRangeGesture) handwritingGesture;
            long jB2 = u84.B(x5iVar, o41.d0(selectRangeGesture.getSelectionStartArea()), o41.d0(selectRangeGesture.getSelectionEndArea()), selectRangeGesture.getGranularity() == 1 ? 1 : 0);
            if (tny.c(jB2)) {
                return d(selectRangeGesture, ucrVar);
            }
            ucrVar.invoke(new duv((int) (jB2 >> 32), (int) (jB2 & 4294967295L)));
            if (llyVar != null) {
                llyVar.e(true);
            }
        }
        return 1;
    }

    public static boolean r(x5i x5iVar, PreviewableHandwritingGesture previewableHandwritingGesture, lly llyVar, CancellationSignal cancellationSignal) {
        dny dnyVar;
        vf1 vf1Var = x5iVar.j;
        if (vf1Var != null) {
            fny fnyVarH = x5iVar.h();
            if (vf1Var.equals((fnyVarH == null || (dnyVar = fnyVarH.a.a) == null) ? null : dnyVar.a)) {
                byte b = 1;
                if (previewableHandwritingGesture instanceof SelectGesture) {
                    SelectGesture selectGesture = (SelectGesture) previewableHandwritingGesture;
                    if (llyVar != null) {
                        long jA = u84.A(x5iVar, o41.d0(selectGesture.getSelectionArea()), selectGesture.getGranularity() != 1 ? 0 : 1);
                        x5i x5iVar2 = llyVar.d;
                        if (x5iVar2 != null) {
                            x5iVar2.y(jA);
                        }
                        x5i x5iVar3 = llyVar.d;
                        if (x5iVar3 != null) {
                            x5iVar3.u(tny.b);
                        }
                        if (!tny.c(jA)) {
                            llyVar.u(false);
                            llyVar.r(rhf.None);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof DeleteGesture) {
                    DeleteGesture deleteGesture = (DeleteGesture) previewableHandwritingGesture;
                    if (llyVar != null) {
                        long jA2 = u84.A(x5iVar, o41.d0(deleteGesture.getDeletionArea()), deleteGesture.getGranularity() != 1 ? 0 : 1);
                        x5i x5iVar4 = llyVar.d;
                        if (x5iVar4 != null) {
                            x5iVar4.u(jA2);
                        }
                        x5i x5iVar5 = llyVar.d;
                        if (x5iVar5 != null) {
                            x5iVar5.y(tny.b);
                        }
                        if (!tny.c(jA2)) {
                            llyVar.u(false);
                            llyVar.r(rhf.None);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof SelectRangeGesture) {
                    SelectRangeGesture selectRangeGesture = (SelectRangeGesture) previewableHandwritingGesture;
                    if (llyVar != null) {
                        long jB = u84.B(x5iVar, o41.d0(selectRangeGesture.getSelectionStartArea()), o41.d0(selectRangeGesture.getSelectionEndArea()), selectRangeGesture.getGranularity() != 1 ? 0 : 1);
                        x5i x5iVar6 = llyVar.d;
                        if (x5iVar6 != null) {
                            x5iVar6.y(jB);
                        }
                        x5i x5iVar7 = llyVar.d;
                        if (x5iVar7 != null) {
                            x5iVar7.u(tny.b);
                        }
                        if (!tny.c(jB)) {
                            llyVar.u(false);
                            llyVar.r(rhf.None);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof DeleteRangeGesture) {
                    DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) previewableHandwritingGesture;
                    if (llyVar != null) {
                        long jB2 = u84.B(x5iVar, o41.d0(deleteRangeGesture.getDeletionStartArea()), o41.d0(deleteRangeGesture.getDeletionEndArea()), deleteRangeGesture.getGranularity() != 1 ? 0 : 1);
                        x5i x5iVar8 = llyVar.d;
                        if (x5iVar8 != null) {
                            x5iVar8.u(jB2);
                        }
                        x5i x5iVar9 = llyVar.d;
                        if (x5iVar9 != null) {
                            x5iVar9.y(tny.b);
                        }
                        if (!tny.c(jB2)) {
                            llyVar.u(false);
                            llyVar.r(rhf.None);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new zj5(llyVar, b));
                }
                return true;
            }
        }
        return false;
    }

    public static void s(PendingIntent pendingIntent) {
        try {
            pendingIntent.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
        } catch (PendingIntent.CanceledException e) {
            Log.e("TextClassification", "error sending pendingIntent: " + pendingIntent + " error: " + e);
        }
    }

    public static void t(AccessibilityEvent accessibilityEvent, boolean z) {
        accessibilityEvent.setAccessibilityDataSensitive(z);
    }

    public static void u(EditorInfo editorInfo) {
        editorInfo.setSupportedHandwritingGestures(iz4.j(SelectGesture.class, DeleteGesture.class, SelectRangeGesture.class, DeleteRangeGesture.class, JoinOrSplitGesture.class, InsertGesture.class, RemoveSpaceGesture.class));
        editorInfo.setSupportedHandwritingGesturePreviews(w52.a0(new Class[]{SelectGesture.class, DeleteGesture.class, SelectRangeGesture.class, DeleteRangeGesture.class}));
    }

    public static void v(TextView textView, int i, float f) {
        textView.setLineHeight(i, f);
    }

    public static final void w(c04 c04Var, jq5 jq5Var) {
        jq5Var.getClass();
        if (Build.VERSION.SDK_INT >= 34) {
            c04Var.a(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1, jq5Var);
        }
    }

    public static void x(ActivityOptions activityOptions) {
        activityOptions.setShareIdentityEnabled(false);
    }

    public static void y(SurfaceView surfaceView) {
        surfaceView.setSurfaceLifecycle(2);
    }

    public static final Exception z(HealthConnectException healthConnectException) {
        int errorCode = healthConnectException.getErrorCode();
        if (errorCode == 3) {
            return new IllegalArgumentException(healthConnectException.getMessage());
        }
        if (errorCode == 4) {
            return new IOException(healthConnectException.getMessage());
        }
        if (errorCode != 5) {
            return errorCode != 6 ? new IllegalStateException(healthConnectException.getMessage()) : new RemoteException(healthConnectException.getMessage());
        }
        return new SecurityException(healthConnectException.getMessage());
    }
}
