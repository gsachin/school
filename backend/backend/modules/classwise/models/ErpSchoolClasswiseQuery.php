<?php

namespace app\modules\classwise\models;

/**
 * This is the ActiveQuery class for [[ErpSchoolClasswise]].
 *
 * @see ErpSchoolClasswise
 */
class ErpSchoolClasswiseQuery extends \yii\db\ActiveQuery
{
    /*public function active()
    {
        return $this->andWhere('[[status]]=1');
    }*/

    /**
     * @inheritdoc
     * @return ErpSchoolClasswise[]|array
     */
    public function all($db = null)
    {
        return parent::all($db);
    }

    /**
     * @inheritdoc
     * @return ErpSchoolClasswise|array|null
     */
    public function one($db = null)
    {
        return parent::one($db);
    }
}
