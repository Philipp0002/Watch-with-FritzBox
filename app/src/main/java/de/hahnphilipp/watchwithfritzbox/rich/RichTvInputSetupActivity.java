package de.hahnphilipp.watchwithfritzbox.rich;

import android.app.Activity;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.TextView;

import de.hahnphilipp.watchwithfritzbox.R;
import de.hahnphilipp.watchwithfritzbox.utils.EpgUtils;
import de.hahnphilipp.watchwithfritzbox.utils.UIThread;

public class RichTvInputSetupActivity extends Activity {

    private TextView progressText;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rich_tv_input_setup);

        progressText = findViewById(R.id.rich_input_progress_text);

        AsyncTask.execute(() -> {
            progressText.post(() -> progressText.setText(R.string.rich_input_setup_insert_channels));
            RichTvUtils.reinsertChannels(getApplicationContext());
            progressText.post(() -> progressText.setText(R.string.rich_input_setup_insert_epg_events));
            RichTvUtils.reinsertAllEpgEvents(getApplicationContext(), EpgUtils.getAllEvents(getApplicationContext()));
            progressText.post(() -> progressText.setText(R.string.rich_input_setup_insert_finishing));

            UIThread.run(this::finish);
        });

    }


}
