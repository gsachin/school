<?php

use yii\helpers\Html;
use yii\widgets\ActiveForm;

/* @var $this yii\web\View */
/* @var $model app\modules\examination\models\ErpTimeTable */
/* @var $form yii\widgets\ActiveForm */
?>

<div class="erp-master-examination-form">

     <?php $form = ActiveForm::begin(array('options'=>array("class"=>'smart-form'))); ?>
     
    
    <fieldset>
   <div class="row">
      <section class="col col-3">
         <label class="input">
         <?= $form->field($model, 'timetable_school_class_uuid')->dropDownList([$classdetail], ['prompt' => 'Choose One']) ?>
         </label>
      </section>
      <section class="col col-3">
         <label class="input">
         <?= $form->field($model, 'timetable_subject_uuid')->dropDownList([$subjectdetail], ['prompt' => 'Choose One']) ?>
         </label>
      </section>
     <section class="col col-2">
         <label class="input">
         <?= $form->field($model, 'section_uuid')->dropDownList([$sectiondetail], ['prompt' => 'Choose One']) ?>
         </label>
      </section>
      <section class="col col-2">
         <label class="input">
         <?= $form->field($model, 'timetable_start_time')->textInput(['type' => 'time']) ?>
         </label>
      </section>
      <section class="col col-2">
         <label class="input">
         <?= $form->field($model, 'timetable_end_date')->textInput(['type' => 'time']) ?>
         </label>
      </section>

<div class="example-1">
  <div class="example-2"> 
    <p>Example one</p>
    <p>Example two</p>

    <button class="btn-copy">Copy</button>
  </div>
</div>
  
</fieldset>
</div>

<footer>

   <?= Html::submitButton('Save', ['class' => 'btn btn-primary']) ?>
   

</footer>

    <?php ActiveForm::end(); ?>
