<?php

use yii\helpers\Html;


/* @var $this yii\web\View */
/* @var $model app\modules\schoolmanagement\models\ErpTimeTable */

$this->title = 'Create Erp Time Table';
$this->params['breadcrumbs'][] = ['label' => 'Erp Time Tables', 'url' => ['index']];
$this->params['breadcrumbs'][] = $this->title;
?>
<div class="erp-time-table-create">

    <h1><?= Html::encode($this->title) ?></h1>

    <?= $this->render('_form', [
        'model' => $model,
		'classdetail' => $classdetail,
		'subjectdetail' => $subjectdetail,
                 'sectiondetail' => $sectiondetail
    ]) ?>

</div>
  <script type="text/javascript">

$(function(){
  $(".btn-copy").on('click', function(){
	  alert('here');
    var ele = $(this).closest('.example-2').clone(true);
    $(this).closest('.example-2').after(ele);
  })
})
    </script>