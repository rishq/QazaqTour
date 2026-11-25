package defpackage;

import android.content.res.Resources;
import android.util.TypedValue;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailException;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d9s implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingDetailActivity c;

    public /* synthetic */ d9s(RecordingDetailActivity recordingDetailActivity, byte b) {
        this.b = b;
        this.c = recordingDetailActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws RecordingDetailException {
        byte b = this.b;
        RecordingDetailActivity recordingDetailActivity = this.c;
        switch (b) {
            case 0:
                int i = RecordingDetailActivity.B1;
                return recordingDetailActivity.P();
            case 1:
                int i2 = RecordingDetailActivity.B1;
                return recordingDetailActivity.P();
            case 2:
                int i3 = RecordingDetailActivity.B1;
                return recordingDetailActivity.P();
            case 3:
                int i4 = RecordingDetailActivity.B1;
                return recordingDetailActivity.P();
            case 4:
                int i5 = RecordingDetailActivity.B1;
                Serializable serializableExtra = recordingDetailActivity.getIntent().getSerializableExtra("this is the identifier key");
                tcs tcsVar = serializableExtra instanceof tcs ? (tcs) serializableExtra : null;
                if (tcsVar != null) {
                    return tcsVar;
                }
                throw new RecordingDetailException("recording identifier argument is required");
            case 5:
                int i6 = RecordingDetailActivity.B1;
                return recordingDetailActivity.getIntent().getStringExtra("this is the new recording name key");
            case 6:
                int i7 = RecordingDetailActivity.B1;
                return Long.valueOf(recordingDetailActivity.getIntent().getLongExtra("this is the loaded trail id key", 0L));
            case 7:
                int i8 = RecordingDetailActivity.B1;
                return Boolean.valueOf(recordingDetailActivity.getIntent().getBooleanExtra("this is the should skip review flow key", false));
            case 8:
                int i9 = RecordingDetailActivity.B1;
                return Boolean.valueOf(recordingDetailActivity.getIntent().getBooleanExtra("this is the show review edit key", false));
            case 9:
                int i10 = RecordingDetailActivity.B1;
                return Boolean.valueOf(recordingDetailActivity.getIntent().getBooleanExtra("is_deep_link", false));
            case 10:
                int i11 = RecordingDetailActivity.B1;
                return Boolean.valueOf(recordingDetailActivity.getIntent().getBooleanExtra("show_memory", false));
            case 11:
                int i12 = RecordingDetailActivity.B1;
                return recordingDetailActivity.getIntent().getStringExtra("show_tagalong_accept_tag");
            case 12:
                int i13 = RecordingDetailActivity.B1;
                recordingDetailActivity.Y.g(Boolean.TRUE);
                return Unit.a;
            case 13:
                int i14 = RecordingDetailActivity.B1;
                recordingDetailActivity.Y.g(Boolean.TRUE);
                return Unit.a;
            case 14:
                int i15 = RecordingDetailActivity.B1;
                return recordingDetailActivity.getIntent().getStringExtra("map_slug");
            case 15:
                int i16 = RecordingDetailActivity.B1;
                recordingDetailActivity.O().R6(false);
                return Unit.a;
            case 16:
                int i17 = RecordingDetailActivity.B1;
                recordingDetailActivity.O().Q6(false);
                return Unit.a;
            case 17:
                int i18 = RecordingDetailActivity.B1;
                recordingDetailActivity.O().R6(true);
                return Unit.a;
            case 18:
                int i19 = RecordingDetailActivity.B1;
                TypedValue typedValue = new TypedValue();
                Resources.Theme theme = recordingDetailActivity.X.getTheme();
                if (theme != null) {
                    theme.resolveAttribute(R.attr.denaliColorBackgroundPrimary, typedValue, true);
                }
                return Integer.valueOf(typedValue.data);
            case 19:
                int i20 = RecordingDetailActivity.B1;
                return (tj) z68.c(recordingDetailActivity.getLayoutInflater(), R.layout.activity_recording_details, null, false);
            case 20:
                t18 t18Var = recordingDetailActivity.z;
                if (t18Var != null) {
                    return new jgt(t18Var, recordingDetailActivity.I());
                }
                Intrinsics.l("reviewCommentViewModelFactory");
                throw null;
            case 21:
                int i21 = RecordingDetailActivity.B1;
                return recordingDetailActivity.P();
            default:
                jyk jykVar = jyk.PostActivityToast;
                int i22 = RecordingDetailActivity.B1;
                recordingDetailActivity.A(new w13((Object) recordingDetailActivity, (Object) jykVar, (byte) 4));
                return Unit.a;
        }
    }
}
