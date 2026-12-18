/*
 * Copyright (c) 2016 Stacktips {link: http://stacktips.com}.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.stacktips.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.PaintDrawable;
import android.os.Build;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class DayView extends TextView {
    private Date date;
    private List<DayDecorator> decorators;

    private Paint paint;

    int color = Color.TRANSPARENT;

    public DayView(Context context) {
        this(context, null, 0);
    }

    public DayView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    @SuppressLint("NewApi")
    @Override
    protected void onDraw(Canvas canvas) {

        setTextAlignment(TEXT_ALIGNMENT_CENTER);
        float canvasWidth = getWidth();
        float canvasHeight = getHeight();
        float ratio=getResources().getDisplayMetrics().scaledDensity;

        paint = new Paint();
        paint.setColor(color);
        canvas.drawCircle(canvasWidth/2, canvasHeight/2, (canvasHeight-(ratio*8))/2, paint);

        int spSize = 16;
        float scaledSizeInPixels = spSize * getResources().getDisplayMetrics().scaledDensity;

        Paint textPaint = new Paint();
        textPaint.setColor(Color.WHITE);
        textPaint.setTextSize(scaledSizeInPixels);
        canvas.drawText(getText().toString(),(canvasWidth-(ratio*20))/2, (canvasHeight+10)/2, textPaint);
    }

    public DayView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.CUPCAKE) {
            if (isInEditMode())
                return;
        }
    }

    public void bind(Date date, List<DayDecorator> decorators) {
        this.date = date;
        this.decorators = decorators;

        final SimpleDateFormat df = new SimpleDateFormat("d");
        int day = Integer.parseInt(df.format(date));
        setText(String.valueOf(day));
    }

    public void decorate() {
        //Set custom decorators
        if (null != decorators) {
            for (DayDecorator decorator : decorators) {
                decorator.decorate(this);
            }
        }
    }


    public void setColorRadius(int color){
        this.color = color;
        invalidate();
    }

    public Date getDate() {
        return date;
    }


}