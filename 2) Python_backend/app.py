from flask import Flask, jsonify, request
import pandas as pd
import numpy as np
from sklearn.linear_model import LogisticRegression

app = Flask(__name__)

@app.route("/get-list", methods=['POST'])
def get_list():

    data = request.get_json()
    list1 = data.get('list1')
    list2 = data.get('list2')
    df = pd.DataFrame(list1)
    df0 = pd.DataFrame(list2)
    df0 = df0[["monthlyCharges","paperlessBilling"]]
    x = df[["monthlyCharges", "paperlessBilling"]]
    y = df["churn"]
    lg = LogisticRegression()
    lg.fit(x,y)
    y_pred = lg.predict(df0)
    df0 = pd.DataFrame(list2)
    df0 = df0.drop(columns=["churn"])
    df0["churn"] = y_pred.astype(int)
    list_of_dicts = df0.to_dict(orient='records')
    
    return jsonify(list_of_dicts)

if __name__ == "__main__":
    app.run(port=5000)
