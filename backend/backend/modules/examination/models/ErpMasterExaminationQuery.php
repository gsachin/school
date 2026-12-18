<?php

namespace app\modules\examination\models;

/**
 * This is the ActiveQuery class for [[ErpMasterExamination]].
 *
 * @see ErpMasterExamination
 */
class ErpMasterExaminationQuery extends \yii\db\ActiveQuery
{
    /*public function active()
    {
        return $this->andWhere('[[status]]=1');
    }*/

    /**
     * @inheritdoc
     * @return ErpMasterExamination[]|array
     */
    public function all($db = null)
    {
        return parent::all($db);
    }

    /**
     * @inheritdoc
     * @return ErpMasterExamination|array|null
     */
    public function one($db = null)
    {
        return parent::one($db);
    }
}
