package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oc00 {
    public static qc00 a(int i) {
        if (i == R.string.trail_details_button_text_download) {
            return qc00.Download;
        }
        if (i == R.string.downloaded || i == R.string.trail_details_button_text_downloaded) {
            return qc00.Downloaded;
        }
        if (i == R.string.downloading) {
            return qc00.Downloading;
        }
        if (i == R.string.navigate) {
            return qc00.Navigate;
        }
        if (i == R.string.show_map) {
            return qc00.ShowMap;
        }
        if (i == R.string.map) {
            return qc00.Map;
        }
        if (i == R.string.flyovers_play) {
            return qc00.Play;
        }
        if (i == R.string.flyovers_preview) {
            return qc00.PreviewRoute;
        }
        return i == R.string.navigator_start ? qc00.Start : qc00.Unknown;
    }
}
