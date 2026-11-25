package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import ch.qos.logback.classic.Level;
import com.google.android.material.chip.Chip;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o8b extends s0f {
    public final /* synthetic */ bl4 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8b(bl4 bl4Var) {
        super((byte) 5);
        this.i = bl4Var;
    }

    @Override // defpackage.s0f
    public final b8 o(int i) {
        return new b8(AccessibilityNodeInfo.obtain(this.i.n(i).a));
    }

    @Override // defpackage.s0f
    public final b8 r(int i) {
        bl4 bl4Var = this.i;
        int i2 = i == 2 ? bl4Var.l : bl4Var.m;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return o(i2);
    }

    @Override // defpackage.s0f
    public final boolean w(int i, int i2, Bundle bundle) {
        int i3;
        bl4 bl4Var = this.i;
        Chip chip = bl4Var.j;
        if (i == -1) {
            WeakHashMap weakHashMap = tj20.a;
            return chip.performAccessibilityAction(i2, bundle);
        }
        if (i2 == 1) {
            return bl4Var.p(i);
        }
        if (i2 == 2) {
            return bl4Var.j(i);
        }
        boolean z = false;
        if (i2 == 64) {
            AccessibilityManager accessibilityManager = bl4Var.i;
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i3 = bl4Var.l) == i) {
                return false;
            }
            if (i3 != Integer.MIN_VALUE) {
                bl4Var.l = Level.ALL_INT;
                chip.invalidate();
                bl4Var.q(i3, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
            }
            bl4Var.l = i;
            chip.invalidate();
            bl4Var.q(i, 32768);
            return true;
        }
        if (i2 == 128) {
            if (bl4Var.l != i) {
                return false;
            }
            bl4Var.l = Level.ALL_INT;
            chip.invalidate();
            bl4Var.q(i, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
            return true;
        }
        Chip chip2 = bl4Var.o;
        if (i2 == 16) {
            if (i == 0) {
                return chip2.performClick();
            }
            if (i == 1) {
                chip2.playSoundEffect(0);
                View.OnClickListener onClickListener = chip2.i;
                if (onClickListener != null) {
                    onClickListener.onClick(chip2);
                    z = true;
                }
                if (chip2.t) {
                    chip2.s.q(1, 1);
                }
            }
        }
        return z;
    }
}
