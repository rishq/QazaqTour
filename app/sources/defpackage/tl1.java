package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tl1 {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        tb6 sb6Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                sb6Var = new sb6(clipData, 3);
            } else {
                ub6 ub6Var = new ub6();
                ub6Var.b = clipData;
                ub6Var.c = (byte) 3;
                sb6Var = ub6Var;
            }
            tj20.j(textView, sb6Var.build());
            return true;
        } finally {
            textView.endBatchEdit();
        }
    }
}
